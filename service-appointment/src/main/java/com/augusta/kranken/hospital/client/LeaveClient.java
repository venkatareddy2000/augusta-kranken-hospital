package com.augusta.kranken.hospital.client;

import java.time.LocalDate;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "service-staff", path = "/api/leave", contextId = "leaveClient")
public interface LeaveClient {

	@GetMapping("/staffId/{staffId}/date/{date}")
	public ResponseEntity<Boolean> isStaffOnLeave(@PathVariable String staffId,
			@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date);
}
