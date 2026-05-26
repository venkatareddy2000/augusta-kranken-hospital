package com.augusta.kranken.hospital.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.augusta.kranken.hospital.dto.request.HospitalRequest;
import com.augusta.kranken.hospital.dto.request.HospitalResponse;
import com.augusta.kranken.hospital.service.HospitalService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/hospital")
@Slf4j
public class HospitalController {

	private HospitalService hospitalService;

	public HospitalController(HospitalService hospitalService) {
		this.hospitalService = hospitalService;
	}

	@PostMapping
	public ResponseEntity<HospitalResponse> createHospital(@RequestBody HospitalRequest hospitalReqeust) {
		log.info("Received the request to create hospital entry");
		HospitalResponse hospitalResponse = hospitalService.create(hospitalReqeust);
		log.info("Created hospital entry with Id : " + hospitalResponse.getId());
		return ResponseEntity.status(HttpStatus.CREATED).body(hospitalResponse);
	}

	@GetMapping("/hospitalId/{hospitalId}")
	public ResponseEntity<HospitalResponse> getHospital(@PathVariable String hospitalId) {
		log.info("Received the request to get the hospital details with Id : " + hospitalId);
		HospitalResponse hospitalResponse = hospitalService.getHospitalById(hospitalId);
		log.info("Returning the hospital response");
		return ResponseEntity.status(HttpStatus.OK).body(hospitalResponse);
	}

	@PutMapping("/hospitalId/{hospitalId}")
	public ResponseEntity<HospitalResponse> updateHospital(@PathVariable String hospitalId,
			@RequestBody HospitalRequest hospitalReqeust) {
		log.info("Received the request to update hospital with Id : " + hospitalId);
		HospitalResponse hospitalResponse = hospitalService.updateHospitalById(hospitalId, hospitalReqeust);
		log.info("Updated hospital with Id : " + hospitalResponse.getId());
		return ResponseEntity.status(HttpStatus.CREATED).body(hospitalResponse);
	}

	@DeleteMapping("/hospitalId/{hospitalId}")
	public ResponseEntity<String> deleteHospital(@PathVariable String hospitalId) {
		log.info("Received the request to delete the hospital details with Id : " + hospitalId);
		hospitalService.deleteHospitalById(hospitalId);
		log.info("Returning the hospital response");
		return ResponseEntity.status(HttpStatus.OK).body("Hospital deleted successfully!!");
	}
}
