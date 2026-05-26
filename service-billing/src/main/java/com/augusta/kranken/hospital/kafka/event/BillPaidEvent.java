package com.augusta.kranken.hospital.kafka.event;

import java.time.LocalDateTime;

import com.augusta.kranken.hospital.enums.PaymentMode;
import com.augusta.kranken.hospital.enums.PaymentStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BillPaidEvent {

	private String billId;

	private PaymentStatus paymentStatus;

	private PaymentMode paymentMode;

	private LocalDateTime paidAt;

}
