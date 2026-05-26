package com.augusta.kranken.hospital.kafka.producer;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.augusta.kranken.hospital.kafka.event.BillPaidEvent;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class BillPaidEventProducer {

	private KafkaTemplate<String, Object> kafkaTemplate;

	@Value("${kafka.topic.name}")
	private String topic;

	public BillPaidEventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}

	public void publishBillPaidEvent(BillPaidEvent billPaidEvent) {
		kafkaTemplate.send(topic, billPaidEvent.getBillId(), billPaidEvent).whenComplete((result, exception) -> {
			if (exception == null) {
				log.info("Key : " + billPaidEvent.getBillId());
				log.info("Value : " + billPaidEvent);
				log.info("Topic : " + result.getRecordMetadata().topic());
				log.info("Offset : " + result.getRecordMetadata().offset());
				log.info("Partition : " + result.getRecordMetadata().partition());
			} else {
				log.info("Failed in sending the message : " + exception.getMessage());
			}
		});
	}

}
