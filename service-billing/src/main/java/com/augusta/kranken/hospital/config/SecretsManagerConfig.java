package com.augusta.kranken.hospital.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.secretsmanager.SecretsManagerClient;

@Configuration
public class SecretsManagerConfig {

	private AwsProperties awsProperties;

	public SecretsManagerConfig(AwsProperties awsProperties) {
		this.awsProperties = awsProperties;
	}

	@Bean
	SecretsManagerClient secretsManagerClient() {
		return SecretsManagerClient.builder().region(Region.of(awsProperties.getRegion())).build();
	}

}
