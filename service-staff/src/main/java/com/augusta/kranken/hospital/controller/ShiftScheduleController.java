package com.augusta.kranken.hospital.controller;

import java.time.LocalDate;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.augusta.kranken.hospital.dto.request.ShiftScheduleRequest;
import com.augusta.kranken.hospital.dto.response.ShiftScheduleResponse;
import com.augusta.kranken.hospital.dto.response.ShiftTimingsResponse;
import com.augusta.kranken.hospital.service.ShiftScheduleService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/shift-schedule")
@Slf4j
public class ShiftScheduleController {

	private ShiftScheduleService shiftScheduleService;

	public ShiftScheduleController(ShiftScheduleService shiftScheduleService) {
		this.shiftScheduleService = shiftScheduleService;
	}

	@PostMapping
	public ResponseEntity<ShiftScheduleResponse> createSchedule(
			@RequestBody ShiftScheduleRequest shiftScheduleRequest) {
		log.info("Received the request to schedule shift with ID : {}", shiftScheduleRequest.getShiftId());
		ShiftScheduleResponse shiftScheduleResponse = shiftScheduleService.createShiftSchedule(shiftScheduleRequest);
		return ResponseEntity.ok(shiftScheduleResponse);
	}

	@GetMapping("/scheduleId/{scheduleId}")
	public ResponseEntity<ShiftScheduleResponse> getScheduleResponseById(@PathVariable String scheduleId) {
		log.info("Received the reques to get the details for schedule with ID : {}", scheduleId);
		ShiftScheduleResponse shiftScheduleResponse = shiftScheduleService.getShiftScheduleById(scheduleId);
		return ResponseEntity.ok(shiftScheduleResponse);
	}

	@PutMapping("/scheduleId/{scheduleId}")
	public ResponseEntity<ShiftScheduleResponse> updateSchedule(@PathVariable String scheduleId,
			@RequestBody ShiftScheduleRequest shiftScheduleRequest) {
		log.info("Received the reques to update the details for schedule ID : {}", scheduleId);
		ShiftScheduleResponse shiftScheduleResponse = shiftScheduleService.updateShiftScheduleById(scheduleId,
				shiftScheduleRequest);
		return ResponseEntity.ok(shiftScheduleResponse);
	}

	@DeleteMapping("/scheduleId/{scheduleId}")
	public ResponseEntity<String> deleteSchedule(@PathVariable String scheduleId) {
		log.info("Received the reques to delete the details for schedule ID : {}", scheduleId);
		shiftScheduleService.deleteShiftScheduleById(scheduleId);
		return ResponseEntity.ok("Shift Schedule Deleted successfully");
	}

	@GetMapping("/timing")
	public ResponseEntity<ShiftTimingsResponse> getShiftTimings(@RequestParam String staffId,
			@RequestParam LocalDate date) {
		log.info("Received the request to get shift detail with staff ID : {}", staffId);
		ShiftTimingsResponse shiftTimingsResponse = shiftScheduleService.getShiftTimings(staffId, date);
		return ResponseEntity.ok(shiftTimingsResponse);
	}

}
