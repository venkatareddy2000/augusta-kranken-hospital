package com.augusta.kranken.hospital.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.augusta.kranken.hospital.dto.BillPdfData;
import com.augusta.kranken.hospital.kafka.event.BillPaidEvent;
import com.augusta.kranken.hospital.service.BillPdfOrchestrator;
import com.augusta.kranken.hospital.service.BillPdfService;
import com.augusta.kranken.hospital.service.BillService;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class BillPaidEventConsumer {

	private BillPdfOrchestrator billPdfOrchestrator;

	private BillPdfService billPdfService;

	private BillService billService;

	public BillPaidEventConsumer(BillPdfOrchestrator billPdfOrchestrator, BillPdfService billPdfService,
			BillService billService) {
		this.billPdfOrchestrator = billPdfOrchestrator;
		this.billPdfService = billPdfService;
		this.billService = billService;
	}

	@KafkaListener(topics = "${kafka.topic.name}", groupId = "bill-pdf-generation-group")
	public void handleBillPaidEvent(BillPaidEvent billPaidEvent) {

		log.info("Received BillPaidEven for bill Id : {}", billPaidEvent.getBillId());

		BillPdfData billPdfData = billPdfOrchestrator.buildBillPdfData(billPaidEvent.getBillId());

		String objectKey = billPdfService.generatePdf(billPdfData);

		billService.updateBillS3Url(billPaidEvent.getBillId(), objectKey);

	}

}
