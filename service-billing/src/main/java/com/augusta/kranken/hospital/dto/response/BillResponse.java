package com.augusta.kranken.hospital.dto.response;

import com.augusta.kranken.hospital.enums.PaymentMode;
import com.augusta.kranken.hospital.enums.PaymentStatus;

import lombok.Data;

@Data
public class BillResponse {

	private String id;

	private String invoiceNumber;

	private String patientId;

	private double total;

	private PaymentStatus paymentStatus;

	private PaymentMode paymentMode;

	private String downloadUrl;

}
