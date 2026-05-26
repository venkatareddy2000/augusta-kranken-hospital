package com.augusta.kranken.hospital.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@ConfigurationProperties(prefix = "aws.s3")
@Component
public class AwsS3Properties {

	private String bucketName;

	private String region;

}
