package com.augusta.kranken.hospital.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.augusta.kranken.hospital.dto.response.PatientResponse;

@FeignClient(name = "service-patient", path = "/api/patient")
public interface PatientClient {

	@GetMapping("/patientId/{patientId}")
	public ResponseEntity<PatientResponse> getPatientById(@PathVariable String patientId);
}
