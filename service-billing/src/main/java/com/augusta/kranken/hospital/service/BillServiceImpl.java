package com.augusta.kranken.hospital.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.augusta.kranken.hospital.dao.BillRepository;
import com.augusta.kranken.hospital.dto.request.BillItemRequest;
import com.augusta.kranken.hospital.dto.request.BillRequest;
import com.augusta.kranken.hospital.dto.request.PaymentUpdateRequest;
import com.augusta.kranken.hospital.dto.request.ServiceCatalogResponse;
import com.augusta.kranken.hospital.dto.response.AddressResponse;
import com.augusta.kranken.hospital.dto.response.BillResponse;
import com.augusta.kranken.hospital.dto.response.PatientResponse;
import com.augusta.kranken.hospital.enums.IdPrefix;
import com.augusta.kranken.hospital.enums.PaymentStatus;
import com.augusta.kranken.hospital.exception.custom.BillNotFoundException;
import com.augusta.kranken.hospital.kafka.event.BillPaidEvent;
import com.augusta.kranken.hospital.kafka.producer.BillPaidEventProducer;
import com.augusta.kranken.hospital.mapper.BillMapper;
import com.augusta.kranken.hospital.model.Bill;
import com.augusta.kranken.hospital.model.BillItems;
import com.augusta.kranken.hospital.pdf.uploader.S3Uploader;
import com.augusta.kranken.hospital.util.AmountConverter;
import com.augusta.kranken.hospital.util.IdGenerator;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class BillServiceImpl implements BillService {

	private BillRepository billRepository;

	private IdGenerator idGenerator;

	private BillMapper billMapper;

	private PatientCacheService patientCacheService;

	private ServiceCatalogService serviceCatalogService;

	private BillPaidEventProducer billPaidEventProducer;

	private AmountConverter amountConverter;

	private S3Uploader s3Uploader;

	public BillServiceImpl(BillRepository billRepository, IdGenerator idGenerator, BillMapper billMapper,
			PatientCacheService patientCacheService, ServiceCatalogService serviceCatalogService,
			BillPaidEventProducer billPaidEventProducer, AmountConverter amountConverter, S3Uploader s3Uploader) {
		this.billRepository = billRepository;
		this.idGenerator = idGenerator;
		this.billMapper = billMapper;
		this.patientCacheService = patientCacheService;
		this.serviceCatalogService = serviceCatalogService;
		this.billPaidEventProducer = billPaidEventProducer;
		this.amountConverter = amountConverter;
		this.s3Uploader = s3Uploader;
	}

	@Override
	public BillResponse generateBill(BillRequest billRequest) {

		String billId = idGenerator.generateId(IdPrefix.BILL);

		String invoiceNumber = idGenerator.generateId(IdPrefix.INVOICE);

		PatientResponse patient = patientCacheService.getPatient(billRequest.getPatientId());

		List<BillItemRequest> services = billRequest.getServices();

		double subTotal = 0.0d;

		Bill bill = new Bill();

		List<BillItems> items = new ArrayList<>();

		for (BillItemRequest service : services) {

			ServiceCatalogResponse serviceCatalogResponse = serviceCatalogService
					.getServiceCatalogByServiceName(service.getServiceName());

			String billItemId = idGenerator.generateId(IdPrefix.BILL_ITEM);

			BillItems billItems = new BillItems();

			billItems.setId(billItemId);
			billItems.setBill(bill);
			billItems.setService(serviceCatalogResponse.getService());
			billItems.setCategory(serviceCatalogResponse.getCategory());
			billItems.setQuantity(service.getQuantity());
			billItems.setRate(serviceCatalogResponse.getRate());
			billItems.setAmount(service.getQuantity() * serviceCatalogResponse.getRate());

			items.add(billItems);

			subTotal = subTotal + serviceCatalogResponse.getRate() * service.getQuantity();
		}

		double discount = subTotal * 0.10;
		subTotal = subTotal - discount;
		double tax = subTotal * 0.18;
		double total = subTotal + tax;

		bill.setId(billId);
		bill.setInvoiceNumber(invoiceNumber);
		bill.setPatientId(patient.getId());
		bill.setPatientName(patient.getName());
		bill.setPatientPhoneNumber(patient.getPhoneNumber());
		bill.setGender(patient.getGender());
		AddressResponse addressResponse = patient.getAddress();
		String address = addressResponse.getHouseNumber() + ", " + addressResponse.getStreet() + ", "
				+ addressResponse.getCity();
		bill.setAddress(address);
		bill.setBillDate(LocalDate.now());
		bill.setPaymentStatus(PaymentStatus.PENDING);
		bill.setBillItems(items);
		bill.setSubtotal(subTotal);
		bill.setDiscount(discount);
		bill.setTax(tax);
		bill.setTotal(total);
		String totalToWords = amountConverter.convertToWords(total);
		bill.setAmountInWords(totalToWords);

		Bill savedBill = billRepository.save(bill);

		return billMapper.toBillResponse(savedBill);
	}

	@Override
	public BillResponse updatePaymentStatus(PaymentUpdateRequest paymentUpdateRequest, String billId) {
		log.info("Finding the bill details with Id : " + billId);

		Bill bill = billRepository.findById(billId)
				.orElseThrow(() -> new BillNotFoundException("Invalid bill Id : " + billId));

		billMapper.updateBillEntity(paymentUpdateRequest, bill);

		Bill updatedPaymentStatus = billRepository.save(bill);

		BillPaidEvent billPaidEvent = BillPaidEvent.builder().billId(billId)
				.paymentStatus(paymentUpdateRequest.getPaymentStatus())
				.paymentMode(paymentUpdateRequest.getPaymentMode()).paidAt(LocalDateTime.now()).build();

		billPaidEventProducer.publishBillPaidEvent(billPaidEvent);

		return billMapper.toBillResponse(updatedPaymentStatus);

	}

	@Override
	public BillResponse getBill(String billId) {
		log.info("Fetching the database for bill Id : " + billId);

		Bill bill = billRepository.findById(billId)
				.orElseThrow(() -> new BillNotFoundException("No bill available with Id :" + billId));

		return billMapper.toBillResponse(bill);
	}

	@Override
	public void updateBillS3Url(String billId, String objectKey) {

		log.info("Received the request to update s3Url in database for bill Id : {}", billId);

		Bill bill = billRepository.findById(billId)
				.orElseThrow(() -> new BillNotFoundException("Invalid bill Id : " + billId));

		bill.setPdfObjectKey(objectKey);

		billRepository.save(bill);
	}

	@Override
	public String downloadBill(String billId) {

		log.info("Fetching the bill details from repository with bill Id : {}", billId);

		Bill bill = billRepository.findById(billId)
				.orElseThrow(() -> new BillNotFoundException("Invalid bill Id : " + billId));

		String pdfObjectKey = bill.getPdfObjectKey();

		log.info("Generating the presinged url for object key : {}", pdfObjectKey);

		return s3Uploader.generatePresignedUrl(pdfObjectKey);
	}

}
