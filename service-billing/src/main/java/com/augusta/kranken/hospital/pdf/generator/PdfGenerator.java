package com.augusta.kranken.hospital.pdf.generator;

import com.augusta.kranken.hospital.dto.BillPdfData;

public interface PdfGenerator {

	byte[] generateBillPdf(BillPdfData billPdfData);

}
