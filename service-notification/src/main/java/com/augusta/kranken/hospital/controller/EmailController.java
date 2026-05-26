package com.augusta.kranken.hospital.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.augusta.kranken.hospital.dto.request.EmailRequest;
import com.augusta.kranken.hospital.service.EmailService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/notification/email")
@Slf4j
public class EmailController {

	private EmailService emailService;

	public EmailController(EmailService emailService) {
		this.emailService = emailService;
	}

	@PostMapping
	public ResponseEntity<String> sendEmail(@RequestBody EmailRequest emailRequest) {
		log.info("Received the request to send email");
		emailService.sendEmail(emailRequest);
		return ResponseEntity.ok("Email sent successfully");
	}

}
