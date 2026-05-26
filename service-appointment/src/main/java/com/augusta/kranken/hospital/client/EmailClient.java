package com.augusta.kranken.hospital.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.augusta.kranken.hospital.dto.request.EmailRequest;

@FeignClient(name = "service-notification", path = "/api/notification/email")
public interface EmailClient {

	@PostMapping
	public ResponseEntity<String> sendEmail(@RequestBody EmailRequest emailRequest);

}
