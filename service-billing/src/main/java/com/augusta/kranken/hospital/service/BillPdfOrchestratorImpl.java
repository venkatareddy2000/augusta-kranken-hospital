package com.augusta.kranken.hospital.service;

import org.springframework.stereotype.Service;

import com.augusta.kranken.hospital.dto.BillPdfData;
import com.augusta.kranken.hospital.dto.HospitalPdfData;

@Service
public class BillPdfOrchestratorImpl implements BillPdfOrchestrator {

	private BillQueryService billQueryService;

	private HospitalService hospitalService;

	public BillPdfOrchestratorImpl(BillQueryService billQueryService, HospitalService hospitalService) {
		this.billQueryService = billQueryService;
		this.hospitalService = hospitalService;
	}

	@Override
	public BillPdfData buildBillPdfData(String billId) {

		BillPdfData billPdfData = billQueryService.getBillDetailsById(billId);

		HospitalPdfData hospitalPdfData = hospitalService.getHospitalDetails();

		billPdfData.setHospital(hospitalPdfData);

		return billPdfData;
	}

}
