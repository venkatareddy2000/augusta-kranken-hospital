package com.augusta.kranken.hospital.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.augusta.kranken.hospital.config.BrevoProperties;
import com.augusta.kranken.hospital.dto.request.BrevoEmailRequest;

@Service
public class BrevoEmailServiceImpl implements BrevoEmailService {

	private BrevoProperties brevoProperties;

	private RestTemplate restTemplate;

	private SecretManagerService secretManagerService;

	public BrevoEmailServiceImpl(BrevoProperties brevoProperties, RestTemplate restTemplate,
			SecretManagerService secretManagerService) {
		this.brevoProperties = brevoProperties;
		this.restTemplate = restTemplate;
		this.secretManagerService = secretManagerService;
	}

	@Override
	public void sendEmail(BrevoEmailRequest brevoEmailRequest) {
		try {
			String brevoUrl = brevoProperties.getBaseUrl() + brevoProperties.getSendEmailEndpoint();

			HttpHeaders httpHeaders = new HttpHeaders();
			httpHeaders.setContentType(MediaType.APPLICATION_JSON);
			httpHeaders.set("api-key", secretManagerService.getBrevoApiKey());

			Map<String, String> sender = new HashMap<String, String>();
			sender.put("email", brevoProperties.getFromEmail());
			sender.put("name", brevoProperties.getFromName());

			Map<String, String> recipient = new HashMap<String, String>();
			recipient.put("email", brevoEmailRequest.getTo());

			Map<String, Object> body = new HashMap<String, Object>();
			body.put("sender", sender);
			body.put("to", List.of(recipient));
			body.put("subject", brevoEmailRequest.getEmailType().getSubject());
			body.put("htmlContent", brevoEmailRequest.getBody());

			HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, httpHeaders);

			restTemplate.postForEntity(brevoUrl, request, String.class);

		} catch (Exception exception) {
			throw new RuntimeException("Failed to send email via Brevo", exception);
		}

	}

}
