package com.augusta.kranken.hospital.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.augusta.kranken.hospital.dto.request.BillRequest;
import com.augusta.kranken.hospital.dto.request.PaymentUpdateRequest;
import com.augusta.kranken.hospital.dto.response.BillResponse;
import com.augusta.kranken.hospital.service.BillService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/bill")
@Slf4j
public class BillController {

	private BillService billService;

	public BillController(BillService billService) {
		this.billService = billService;
	}

	@PostMapping
	public ResponseEntity<BillResponse> generateBill(@RequestBody BillRequest billRequest) {

		log.info("Received the request to generate bill with patient Id : " + billRequest.getPatientId());

		BillResponse billResponse = billService.generateBill(billRequest);

		log.info("Generated the bill with Invoice number : " + billResponse.getInvoiceNumber());

		return ResponseEntity.ok(billResponse);
	}

	@PatchMapping("/billId/{billId}/payment")
	public ResponseEntity<BillResponse> updatePaymentStatus(@RequestBody PaymentUpdateRequest paymentUpdateRequest,
			@PathVariable String billId) {

		log.info("Received the request to update the payment status for bill Id : " + billId);

		BillResponse billResponse = billService.updatePaymentStatus(paymentUpdateRequest, billId);

		return ResponseEntity.ok(billResponse);
	}

	@GetMapping("/billId/{billId}")
	public ResponseEntity<BillResponse> getBillDetails(@PathVariable String billId) {

		log.info("Received the request to get the bill details with bill Id : " + billId);

		BillResponse billResponse = billService.getBill(billId);

		return ResponseEntity.ok(billResponse);
	}

	@GetMapping("/billId/{billId}/download-bill")
	public ResponseEntity<String> getPresignedBillUrl(@PathVariable String billId) {

		log.info("Received the request to download bill with Id : {}", billId);

		String billUrl = billService.downloadBill(billId);

		return ResponseEntity.ok(billUrl);
	}

}
