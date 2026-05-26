package com.augusta.kranken.hospital.pdf.uploader;

import java.time.Duration;

import org.springframework.stereotype.Component;

import com.augusta.kranken.hospital.config.AwsS3Properties;

import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.GetObjectPresignRequest;
import software.amazon.awssdk.services.s3.presigner.model.PresignedGetObjectRequest;

@Component
public class BillS3UploaderImpl implements S3Uploader {

	private S3Client cachedS3Client;

	private AwsS3Properties awsS3Properties;

	private S3Presigner s3Presigner;

	public BillS3UploaderImpl(AwsS3Properties awsS3Properties, S3Presigner s3Presigner) {
		this.awsS3Properties = awsS3Properties;
		this.s3Presigner = s3Presigner;
	}

	@Override
	public String uploadBillPdf(byte[] pdfBytes, String objectKey) {

		S3Client s3Client = getS3Client();

		PutObjectRequest putObjectRequest = PutObjectRequest.builder().bucket(awsS3Properties.getBucketName())
				.key(objectKey).contentType("application/pdf").build();

		s3Client.putObject(putObjectRequest, RequestBody.fromBytes(pdfBytes));

		return objectKey;
	}

	@Override
	public S3Client getS3Client() {

		if (cachedS3Client != null) {
			return cachedS3Client;
		}

		cachedS3Client = S3Client.builder().region(Region.of(awsS3Properties.getRegion())).build();

		return cachedS3Client;
	}

	@Override
	public String generatePresignedUrl(String objectKey) {

		GetObjectRequest objectRequest = GetObjectRequest.builder().bucket(awsS3Properties.getBucketName())
				.key(objectKey).build();

		GetObjectPresignRequest objectPresignRequest = GetObjectPresignRequest.builder()
				.signatureDuration(Duration.ofMinutes(10)).getObjectRequest(objectRequest).build();

		PresignedGetObjectRequest presignedGetObjectRequest = s3Presigner.presignGetObject(objectPresignRequest);

		return presignedGetObjectRequest.url().toString();
	}

}
