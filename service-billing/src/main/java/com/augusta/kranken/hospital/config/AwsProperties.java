package com.augusta.kranken.hospital.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@ConfigurationProperties(prefix = "aws.s3")
@Data
public class AwsProperties {

	private String accessKey;

	private String secretKey;
	
	private String region;
	
	private String bucketName;

}
