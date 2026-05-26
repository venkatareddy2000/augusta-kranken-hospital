package com.augusta.kranken.hospital.service;

import com.augusta.kranken.hospital.dto.BillPdfData;

public interface BillPdfService {

	public String generatePdf(BillPdfData billPdfData);

}
