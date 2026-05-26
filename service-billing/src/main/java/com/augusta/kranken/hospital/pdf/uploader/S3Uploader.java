package com.augusta.kranken.hospital.pdf.uploader;

import software.amazon.awssdk.services.s3.S3Client;

public interface S3Uploader {

	String uploadBillPdf(byte[] pdfBytes, String fileName);

	S3Client getS3Client();

	String generatePresignedUrl(String objectKey);

}
