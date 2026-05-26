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

import com.augusta.kranken.hospital.dto.request.ShiftOverrideRequest;
import com.augusta.kranken.hospital.dto.response.ShiftOverrideResponse;
import com.augusta.kranken.hospital.service.ShiftOverrideService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/shift-override")
@Slf4j
public class ShiftOverrideController {

	private ShiftOverrideService shiftOverrideService;

	public ShiftOverrideController(ShiftOverrideService shiftOverrideService) {
		this.shiftOverrideService = shiftOverrideService;
	}

	@PostMapping
	public ResponseEntity<ShiftOverrideResponse> createScheduleOverride(
			@RequestBody ShiftOverrideRequest shiftOverrideRequest) {
		log.info("Received the request to override shift with ID : {}", shiftOverrideRequest.getShiftId());
		ShiftOverrideResponse shiftOverrideResponse = shiftOverrideService.createShiftOverride(shiftOverrideRequest);
		return ResponseEntity.ok(shiftOverrideResponse);
	}

	@GetMapping("/overrideId/{overrideId}")
	public ResponseEntity<ShiftOverrideResponse> getSchdeuleOverrideResponseById(@PathVariable String overrideId) {
		log.info("Received the reques to get the details for override with ID : {}", overrideId);
		ShiftOverrideResponse shiftOverrideResponse = shiftOverrideService.getShiftOverrideById(overrideId);
		return ResponseEntity.ok(shiftOverrideResponse);
	}

	@PutMapping("/overrideId/{overrideId}")
	public ResponseEntity<ShiftOverrideResponse> updateScheduleOverride(@PathVariable String overrideId,
			@RequestBody ShiftOverrideRequest shiftOverrideRequest) {
		log.info("Received the reques to update the details for override ID : {}", overrideId);
		ShiftOverrideResponse shiftOverrideResponse = shiftOverrideService.updateShiftOverrideById(overrideId,
				shiftOverrideRequest);
		return ResponseEntity.ok(shiftOverrideResponse);
	}

	@DeleteMapping("/overrideId/{overrideId}")
	public ResponseEntity<String> deleteScheduleOverride(@PathVariable String overrideId) {
		log.info("Received the reques to delete the details for override ID : {}", overrideId);
		shiftOverrideService.deleteShiftOverrideById(overrideId);
		return ResponseEntity.ok("Shift override Deleted successfully");
	}
}
