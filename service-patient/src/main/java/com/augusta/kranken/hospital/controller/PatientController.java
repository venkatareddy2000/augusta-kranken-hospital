package com.augusta.kranken.hospital.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.augusta.kranken.hospital.dto.request.PatientRequest;
import com.augusta.kranken.hospital.dto.response.PatientResponse;
import com.augusta.kranken.hospital.service.PatientService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/patient")
@Slf4j
public class PatientController {

	private PatientService patientService;

	public PatientController(PatientService patientService) {
		this.patientService = patientService;
	}

	@PostMapping
	public ResponseEntity<PatientResponse> createPatient(@RequestBody PatientRequest patientRequest) {
		log.info("Received request to create patient : {}", patientRequest.getName());
		PatientResponse patientResponse = patientService.createPatient(patientRequest);
		log.info("Returning response with patient ID : {}", patientResponse.getId());
		return ResponseEntity.ok(patientResponse);
	}

	@GetMapping("/patientId/{patientId}")
	public ResponseEntity<PatientResponse> getPatientById(@PathVariable String patientId) {
		log.info("Received request to fetch patient details with ID : {}", patientId);
		PatientResponse patientResponse = patientService.getPatientById(patientId);
		log.info("Returning response with patient ID : {}", patientId);
		return ResponseEntity.ok(patientResponse);
	}

	@DeleteMapping("/patientId/{patientId}")
	public ResponseEntity<String> deletePatientById(@PathVariable String patientId) {
		log.info("Received request to delete patient with ID : {}", patientId);
		patientService.deletePatientById(patientId);
		return ResponseEntity.ok("Patient deleted successfully");
	}

	@PutMapping("/patientId/{patientId}")
	public ResponseEntity<PatientResponse> updatePatient(@PathVariable String patientId,
			@RequestBody PatientRequest patientRequest) {
		log.info("Received request to update patient with ID : {}", patientId);
		PatientResponse patientResponse = patientService.updatePatientById(patientId, patientRequest);
		log.info("Returning response of patient with ID : {}", patientId);
		return ResponseEntity.ok(patientResponse);
	}

	@GetMapping("/patientId/{patientId}/exists")
	public ResponseEntity<Boolean> isPatientAvailable(@PathVariable String patientId) {
		log.info("Received request to fetch patient details with ID : {}", patientId);
		Boolean exists = patientService.isPatientAvailable(patientId);
		return ResponseEntity.ok(exists);
	}

}
