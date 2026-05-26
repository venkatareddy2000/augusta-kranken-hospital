package com.augusta.kranken.hospital.service;

import com.augusta.kranken.hospital.dto.request.PatientRequest;
import com.augusta.kranken.hospital.dto.response.PatientResponse;

public interface PatientService {

	PatientResponse createPatient(PatientRequest patientRequest);

	PatientResponse getPatientById(String patientId);

	void deletePatientById(String patientId);

	PatientResponse updatePatientById(String patientId, PatientRequest patientRequest);

	Boolean isPatientAvailable(String patientId);

}
