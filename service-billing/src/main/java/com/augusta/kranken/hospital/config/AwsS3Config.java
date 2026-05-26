package com.augusta.kranken.hospital.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;

@Configuration
public class AwsS3Config {

	private AwsS3Properties awsS3Properties;

	public AwsS3Config(AwsS3Properties awsS3Properties) {
		this.awsS3Properties = awsS3Properties;
	}

	@Bean
	S3Client s3Client() {

		return S3Client.builder().region(Region.of(awsS3Properties.getRegion())).build();

	}

	@Bean
	S3Presigner s3Presigner() {
		return S3Presigner.builder().region(Region.of(awsS3Properties.getRegion())).build();
	}

}
