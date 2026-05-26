package com.augusta.kranken.hospital.dto;

import java.time.LocalDate;
import java.util.List;

import com.augusta.kranken.hospital.enums.PaymentMode;
import com.augusta.kranken.hospital.enums.PaymentStatus;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BillPdfData {

	private HospitalPdfData hospital;

	private PatientPdfData patient;

	private String billId;
	private String invoiceNumber;
	private LocalDate billDate;
	private PaymentMode paymentMode;
	private PaymentStatus paymentStatus;

	private List<BillItemPdfData> items;

	private double subTotal;
	private double tax;
	private double discount;
	private double total;
	private String amountInWords;
}
