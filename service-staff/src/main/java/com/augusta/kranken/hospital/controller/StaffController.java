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

import com.augusta.kranken.hospital.dto.request.StaffRequest;
import com.augusta.kranken.hospital.dto.response.StaffResponse;
import com.augusta.kranken.hospital.service.StaffService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/staff")
@Slf4j
public class StaffController {

	private StaffService staffService;

	public StaffController(StaffService staffService) {
		this.staffService = staffService;
	}

	@PostMapping
	public ResponseEntity<StaffResponse> createStaff(@RequestBody StaffRequest staffRequest) {
		log.info("Received request to create staff : {}", staffRequest.getLastName());
		StaffResponse staffResponse = staffService.createStaff(staffRequest);
		log.info("Returning response with staff ID : {}", staffResponse.getId());
		return ResponseEntity.ok(staffResponse);
	}

	@GetMapping("/staffId/{staffId}")
	public ResponseEntity<StaffResponse> getStaffById(@PathVariable String staffId) {
		log.info("Received request to get staff details with ID : {}", staffId);
		StaffResponse staffResponse = staffService.getStaffById(staffId);
		log.info("Returning response with staff ID : {}", staffId);
		return ResponseEntity.ok(staffResponse);
	}

	@DeleteMapping("/staffId/{staffId}")
	public ResponseEntity<String> deleteStaffById(@PathVariable String staffId) {
		log.info("Received request to delete staff with ID : {}", staffId);
		staffService.deleteStaffById(staffId);
		return ResponseEntity.ok("Staff deleted successfully");
	}

	@PutMapping("/staffId/{staffId}")
	public ResponseEntity<StaffResponse> updateStaff(@PathVariable String staffId,
			@RequestBody StaffRequest staffRequest) {
		log.info("Received request to update staff with ID : {}", staffId);
		StaffResponse staffResponse = staffService.updateStaffById(staffId, staffRequest);
		log.info("Returning response of staff ID : {}", staffId);
		return ResponseEntity.ok(staffResponse);
	}

	@GetMapping("/staffId/{staffId}/exists")
	public ResponseEntity<Boolean> isStaffAvailable(@PathVariable String staffId) {
		log.info("Received request to check staff available with ID : {}", staffId);
		Boolean exists = staffService.isStaffAvailable(staffId);
		return ResponseEntity.ok(exists);
	}

}
