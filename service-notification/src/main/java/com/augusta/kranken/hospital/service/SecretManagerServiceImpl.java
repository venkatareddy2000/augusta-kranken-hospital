package com.augusta.kranken.hospital.service;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.augusta.kranken.hospital.config.AwsProperties;
import com.fasterxml.jackson.databind.ObjectMapper;

import software.amazon.awssdk.services.secretsmanager.SecretsManagerClient;
import software.amazon.awssdk.services.secretsmanager.model.GetSecretValueRequest;

@Service
public class SecretManagerServiceImpl implements SecretManagerService {

	private AwsProperties awsProperties;

	private SecretsManagerClient secretsManagerClient;

	private ObjectMapper objectMapper;

	private String cachedApiKey;

	public SecretManagerServiceImpl(AwsProperties awsProperties, SecretsManagerClient secretManagerClient,
			ObjectMapper objectMapper) {
		this.awsProperties = awsProperties;
		this.secretsManagerClient = secretManagerClient;
		this.objectMapper = objectMapper;
	}

	@Override
	public String getBrevoApiKey() {
		if (cachedApiKey != null) {
			return cachedApiKey;
		}
		GetSecretValueRequest request = GetSecretValueRequest.builder().secretId(awsProperties.getSecretName()).build();
		try {
			String secretString = secretsManagerClient.getSecretValue(request).secretString();
			Map<String, String> secretMap = objectMapper.readValue(secretString, Map.class);
			cachedApiKey = secretMap.get("BREVO_API_KEY");
		} catch (Exception e) {
			throw new RuntimeException("Failed to fetch AWS secret", e);
		}
		return cachedApiKey;
	}
}
