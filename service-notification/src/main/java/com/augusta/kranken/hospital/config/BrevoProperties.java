package com.augusta.kranken.hospital.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@ConfigurationProperties(prefix = "brevo")
@Data
public class BrevoProperties {

	private String baseUrl;

	private String sendEmailEndpoint;

	private String fromEmail;

	private String fromName;
}
