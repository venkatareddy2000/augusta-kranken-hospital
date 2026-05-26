package com.augusta.kranken.hospital.service;

import com.augusta.kranken.hospital.dto.response.PatientResponse;

public interface PatientCacheService {
	
	PatientResponse getPatient(String patientId);
}
