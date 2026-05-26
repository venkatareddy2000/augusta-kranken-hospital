package com.augusta.kranken.hospital.service;

import org.springframework.stereotype.Service;

import com.augusta.kranken.hospital.dto.request.BrevoEmailRequest;
import com.augusta.kranken.hospital.dto.request.EmailRequest;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class EmailServiceImpl implements EmailService {

	private EmailTemplateService emailTemplateService;

	private BrevoEmailService brevoEmailService;

	public EmailServiceImpl(EmailTemplateService emailTemplateService, BrevoEmailService brevoEmailService) {
		this.emailTemplateService = emailTemplateService;
		this.brevoEmailService = brevoEmailService;
	}

	@Override
	public void sendEmail(EmailRequest emailRequest) {

		String htmlBody = emailTemplateService.getTemplate(emailRequest.getEmailType(), emailRequest.getData());

		BrevoEmailRequest brevoEmailRequest = BrevoEmailRequest.builder().to(emailRequest.getTo())
				.emailType(emailRequest.getEmailType()).body(htmlBody).build();

		brevoEmailService.sendEmail(brevoEmailRequest);
	}

}
