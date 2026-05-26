package com.augusta.kranken.hospital.service;

import com.augusta.kranken.hospital.config.S3Secrets;

public interface SecretManagerService {

	public S3Secrets getS3Secrets();

}
