package com.augusta.kranken.hospital.dto.request;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class HospitalResponse {

	private String id;

	private String name;

	private String address;

	private long phoneNumber;

	private String email;

	private String licenseNumber;

	private LocalDateTime createdAt;

	private LocalDateTime updatedAt;
}
