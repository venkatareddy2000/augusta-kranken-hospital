package com.augusta.kranken.hospital.service;

import com.augusta.kranken.hospital.dto.BillPdfData;

public interface BillPdfOrchestrator {
	BillPdfData buildBillPdfData(String billId);
}
