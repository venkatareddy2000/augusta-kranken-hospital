package com.augusta.kranken.hospital.dto.request;

import com.augusta.kranken.hospital.enums.PaymentMode;
import com.augusta.kranken.hospital.enums.PaymentStatus;

import lombok.Data;

@Data
public class PaymentUpdateRequest {

	private PaymentMode paymentMode;

	private PaymentStatus paymentStatus;
}
