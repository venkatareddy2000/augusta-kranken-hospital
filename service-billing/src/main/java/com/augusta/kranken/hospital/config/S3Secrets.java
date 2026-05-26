package com.augusta.kranken.hospital.config;

import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
public class S3Secrets {

	private String accessKey;

	private String secretKey;
}
