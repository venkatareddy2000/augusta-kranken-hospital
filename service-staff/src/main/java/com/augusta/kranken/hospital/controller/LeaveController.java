package com.augusta.kranken.hospital.controller;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.augusta.kranken.hospital.dto.request.LeaveRequest;
import com.augusta.kranken.hospital.dto.response.LeaveResponse;
import com.augusta.kranken.hospital.service.LeaveService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/leave")
@Slf4j
public class LeaveController {

	private LeaveService leaveService;

	public LeaveController(LeaveService leaveService) {
		this.leaveService = leaveService;
	}

	@PostMapping
	public ResponseEntity<LeaveResponse> requestLeave(@RequestBody LeaveRequest leaveRequest) {
		log.info("Received leave request with staff ID : {}", leaveRequest.getStaffId());
		LeaveResponse leaveResponse = leaveService.createLeaveRequest(leaveRequest);
		return ResponseEntity.ok(leaveResponse);
	}

	@GetMapping("/leaveId/{leaveId}")
	public ResponseEntity<LeaveResponse> getLeaveDetails(@PathVariable String leaveId) {
		log.info("Received the request to get leave details with ID : {}", leaveId);
		LeaveResponse leaveResponse = leaveService.getLeaveDetails(leaveId);
		return ResponseEntity.ok(leaveResponse);
	}

	@PostMapping("/leaveId/{leaveId}/approve")
	public ResponseEntity<LeaveResponse> approveLeave(@PathVariable String leaveId) {
		log.info("Received the request to approve leave with ID : {}", leaveId);
		LeaveResponse leaveResponse = leaveService.approveLeave(leaveId);
		return ResponseEntity.ok(leaveResponse);
	}

	@PostMapping("/leaveId/{leaveId}/cancel")
	public ResponseEntity<LeaveResponse> cancelLeave(@PathVariable String leaveId) {
		log.info("Received the request to cancel leave with ID : {}", leaveId);
		LeaveResponse leaveResponse = leaveService.cancelLeave(leaveId);
		return ResponseEntity.ok(leaveResponse);
	}

	@GetMapping("/staffId/{staffId}/date/{date}")
	public ResponseEntity<Boolean> isStaffOnLeave(@PathVariable String staffId,
			@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
		log.info("Received the request to check whether staff is on leave with ID : {}", staffId);
		Boolean isAvailable = leaveService.checkIfStaffIsAvailable(staffId, date);
		return ResponseEntity.ok(isAvailable);
	}

}
