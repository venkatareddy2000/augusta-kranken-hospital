package com.augusta.kranken.hospital.dto.request;

import lombok.Data;

@Data
public class HospitalRequest {

	private String name;

	private String address;

	private long phoneNumber;

	private String email;

	private String licenseNumber;

}
