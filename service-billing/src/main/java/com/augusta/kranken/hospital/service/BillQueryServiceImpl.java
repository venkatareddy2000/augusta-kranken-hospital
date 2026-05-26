package com.augusta.kranken.hospital.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.augusta.kranken.hospital.dao.BillRepository;
import com.augusta.kranken.hospital.dto.BillItemPdfData;
import com.augusta.kranken.hospital.dto.BillPdfData;
import com.augusta.kranken.hospital.dto.PatientPdfData;
import com.augusta.kranken.hospital.exception.custom.BillNotFoundException;
import com.augusta.kranken.hospital.model.Bill;
import com.augusta.kranken.hospital.model.BillItems;

@Service
public class BillQueryServiceImpl implements BillQueryService {

	private BillRepository billRepository;

	public BillQueryServiceImpl(BillRepository billRepository) {
		this.billRepository = billRepository;
	}

	@Override
	public BillPdfData getBillDetailsById(String billId) {

		Bill bill = billRepository.findById(billId)
				.orElseThrow(() -> new BillNotFoundException("Not bill availbale with Id : " + billId));

		PatientPdfData patientPdfData = PatientPdfData.builder().id(bill.getPatientId()).name(bill.getPatientName())
				.phone(bill.getPatientPhoneNumber()).gender(bill.getGender()).address(bill.getAddress()).build();

		BillPdfData billPdfData = BillPdfData.builder().billId(bill.getId()).invoiceNumber(bill.getInvoiceNumber())
				.billDate(bill.getBillDate()).paymentMode(bill.getPaymentMode()).paymentStatus(bill.getPaymentStatus())
				.subTotal(bill.getSubtotal()).tax(bill.getTax()).discount(bill.getDiscount()).total(bill.getTotal())
				.amountInWords(bill.getAmountInWords()).build();

		billPdfData.setPatient(patientPdfData);

		List<BillItems> billItems = bill.getBillItems();

		List<BillItemPdfData> billItemsPdf = new ArrayList<>();

		for (BillItems billItem : billItems) {
			BillItemPdfData billItemPdfData = BillItemPdfData.builder().service(billItem.getService())
					.category(billItem.getCategory()).quantity(billItem.getQuantity()).rate(billItem.getRate())
					.amount(billItem.getAmount()).build();

			billItemsPdf.add(billItemPdfData);
		}

		billPdfData.setItems(billItemsPdf);

		return billPdfData;
	}

}
