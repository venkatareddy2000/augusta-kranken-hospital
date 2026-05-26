package com.augusta.kranken.hospital.dto;

import com.augusta.kranken.hospital.enums.Gender;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PatientPdfData {

	private String id;

	private String name;

	private long phone;

	private Gender gender;

	private String address;

}
