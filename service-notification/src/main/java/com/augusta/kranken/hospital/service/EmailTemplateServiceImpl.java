package com.augusta.kranken.hospital.service;

import java.util.Map;

import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import com.augusta.kranken.hospital.enums.EmailType;

@Service
public class EmailTemplateServiceImpl implements EmailTemplateService {

	private SpringTemplateEngine springTemplateEngine;

	public EmailTemplateServiceImpl(SpringTemplateEngine springTemplateEngine) {
		this.springTemplateEngine = springTemplateEngine;
	}

	@Override
	public String getTemplate(EmailType emailType, Map<String, Object> data) {

		String template;

		switch (emailType) {
		case LEAVE_APPROVED:
			template = "leave-approved";
			break;
		case LEAVE_REJECTED:
			template = "leave-rejected";
			break;
		case APPOINTMENT_CONFIRMED:
			template = "appointment-confirmed";
			break;
		default:
			throw new RuntimeException("Invalid email template");
		}

		Context context = new Context();
		context.setVariables(data);

		return springTemplateEngine.process(template, context);
	}
}
