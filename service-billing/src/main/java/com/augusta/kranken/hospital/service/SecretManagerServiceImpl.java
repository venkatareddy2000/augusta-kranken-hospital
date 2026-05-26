package com.augusta.kranken.hospital.service;

import org.springframework.stereotype.Service;

import com.augusta.kranken.hospital.config.AwsSecretsProperties;
import com.augusta.kranken.hospital.config.S3Secrets;
import com.fasterxml.jackson.databind.ObjectMapper;

import software.amazon.awssdk.services.secretsmanager.SecretsManagerClient;
import software.amazon.awssdk.services.secretsmanager.model.GetSecretValueRequest;

@Service
public class SecretManagerServiceImpl implements SecretManagerService {

	private AwsSecretsProperties awsSecretsProperties;

	private SecretsManagerClient secretsManagerClient;

	private ObjectMapper objectMapper;

	private S3Secrets cachedS3Secrets;

	public SecretManagerServiceImpl(AwsSecretsProperties awsSecretsProperties, SecretsManagerClient secretManagerClient,
			ObjectMapper objectMapper) {
		this.awsSecretsProperties = awsSecretsProperties;
		this.secretsManagerClient = secretManagerClient;
		this.objectMapper = objectMapper;
	}

	@Override
	public S3Secrets getS3Secrets() {

		if (cachedS3Secrets != null) {
			return cachedS3Secrets;
		}

		GetSecretValueRequest request = GetSecretValueRequest.builder()
				.secretId(awsSecretsProperties.getS3Credentials()).build();

		try {
			String secretString = secretsManagerClient.getSecretValue(request).secretString();

			cachedS3Secrets = objectMapper.readValue(secretString, S3Secrets.class);

			return cachedS3Secrets;
		} catch (Exception e) {
			throw new RuntimeException("Failed to fetch AWS secret", e);
		}
	}
}
