package com.augusta.kranken.hospital.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class HospitalPdfData {

	private String name;

	private String address;

	private long phone;

	private String email;

	private String licenseNumber;

}
