package com.augusta.kranken.hospital.client;

import java.time.LocalDate;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.augusta.kranken.hospital.dto.response.ShiftTimingsResponse;

@FeignClient(name = "service-staff", path = "/api/shift-schedule", contextId = "shiftScheduleClient")
public interface ShiftScheduleClient {

	@GetMapping("/timing")
	public ResponseEntity<ShiftTimingsResponse> getShiftTimings(@RequestParam String staffId,
			@RequestParam LocalDate date);

}
