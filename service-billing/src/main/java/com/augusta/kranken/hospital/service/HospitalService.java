package com.augusta.kranken.hospital.service;

import com.augusta.kranken.hospital.dto.HospitalPdfData;
import com.augusta.kranken.hospital.dto.request.HospitalRequest;
import com.augusta.kranken.hospital.dto.request.HospitalResponse;

public interface HospitalService {

	HospitalResponse create(HospitalRequest hospitalReqeust);

	HospitalResponse getHospitalById(String hospitalId);

	void deleteHospitalById(String hospitalId);

	HospitalResponse updateHospitalById(String hospitalId, HospitalRequest hospitalReqeust);

	HospitalPdfData getHospitalDetails();

}
