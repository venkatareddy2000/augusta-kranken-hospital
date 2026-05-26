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

import com.augusta.kranken.hospital.dto.request.ShiftRequest;
import com.augusta.kranken.hospital.dto.response.ShiftResponse;
import com.augusta.kranken.hospital.service.ShiftService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/shift")
@Slf4j
public class ShiftController {

	private ShiftService shiftService;

	public ShiftController(ShiftService shiftService) {
		this.shiftService = shiftService;
	}

	@PostMapping
	public ResponseEntity<ShiftResponse> createShift(@RequestBody ShiftRequest shiftRequest) {
		log.info("Received the request to shift with name : {}", shiftRequest.getShiftName());
		ShiftResponse shiftResponse = shiftService.createShift(shiftRequest);
		return ResponseEntity.ok(shiftResponse);
	}

	@GetMapping("/shiftId/{shiftId}")
	public ResponseEntity<ShiftResponse> getShiftResponseById(@PathVariable String shiftId) {
		log.info("Received the reques to get the details for shift ID : {}", shiftId);
		ShiftResponse shiftResponse = shiftService.getShiftResponseById(shiftId);
		return ResponseEntity.ok(shiftResponse);
	}

	@PutMapping("/shiftId/{shiftId}")
	public ResponseEntity<ShiftResponse> updateShift(@PathVariable String shiftId,
			@RequestBody ShiftRequest shiftRequest) {
		log.info("Received the reques to update the details for shift ID : {}", shiftId);
		ShiftResponse shiftResponse = shiftService.updateShifyById(shiftId, shiftRequest);
		return ResponseEntity.ok(shiftResponse);
	}

	@DeleteMapping("/shiftId/{shiftId}")
	public ResponseEntity<String> deleteShift(@PathVariable String shiftId) {
		log.info("Received the reques to delete the details for shift ID : {}", shiftId);
		shiftService.deleteShiftById(shiftId);
		return ResponseEntity.ok("Shift Deleted successfully");
	}

}
