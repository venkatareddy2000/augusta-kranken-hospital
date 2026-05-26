package com.augusta.kranken.hospital.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.augusta.kranken.hospital.dto.response.StaffResponse;

@FeignClient(name = "service-staff", path = "/api/staff", contextId = "staffClient")
public interface StaffClient {

	@GetMapping("/staffId/{staffId}")
	public ResponseEntity<StaffResponse> getStaffById(@PathVariable String staffId);
}
