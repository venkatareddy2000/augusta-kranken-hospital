package com.augusta.kranken.hospital.dto.response;

import com.augusta.kranken.hospital.enums.PaymentMode;
import com.augusta.kranken.hospital.enums.PaymentStatus;

import lombok.Data;

@Data
public class PaymentUpdateResponse {

	private PaymentMode paymentMode;

	private PaymentStatus paymentStatus;
}
