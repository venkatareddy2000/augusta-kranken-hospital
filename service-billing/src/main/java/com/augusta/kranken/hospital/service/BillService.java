package com.augusta.kranken.hospital.service;

import com.augusta.kranken.hospital.dto.request.BillRequest;
import com.augusta.kranken.hospital.dto.request.PaymentUpdateRequest;
import com.augusta.kranken.hospital.dto.response.BillResponse;

public interface BillService {

	BillResponse generateBill(BillRequest billRequest);

	BillResponse updatePaymentStatus(PaymentUpdateRequest paymentUpdateRequest, String billId);

	BillResponse getBill(String billId);

	void updateBillS3Url(String billId, String s3Url);

	String downloadBill(String billId);

}
