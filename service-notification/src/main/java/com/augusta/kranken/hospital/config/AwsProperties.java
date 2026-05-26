package com.augusta.kranken.hospital.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@ConfigurationProperties(prefix = "aws")
@Data
public class AwsProperties {

	private String secretName;

	private String region;

}
