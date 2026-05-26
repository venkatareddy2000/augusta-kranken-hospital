package com.augusta.kranken.hospital.service;

import org.springframework.stereotype.Service;

import com.augusta.kranken.hospital.dto.BillPdfData;
import com.augusta.kranken.hospital.pdf.generator.PdfGenerator;
import com.augusta.kranken.hospital.pdf.uploader.S3Uploader;

@Service
public class BillPdfServiceImpl implements BillPdfService {

	private PdfGenerator pdfGenerator;

	private S3Uploader s3Uploader;

	public BillPdfServiceImpl(PdfGenerator pdfGenerator, S3Uploader s3Uploader) {
		this.pdfGenerator = pdfGenerator;
		this.s3Uploader = s3Uploader;
	}

	@Override
	public String generatePdf(BillPdfData billPdfData) {

		byte[] pdfBytes = pdfGenerator.generateBillPdf(billPdfData);

		String objectKey = "bills/" + billPdfData.getBillId() + ".pdf";

		return s3Uploader.uploadBillPdf(pdfBytes, objectKey);
	}

}
