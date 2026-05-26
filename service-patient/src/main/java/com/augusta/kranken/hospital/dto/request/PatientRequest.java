package com.augusta.kranken.hospital.dto.request;

import java.time.LocalDate;

import com.augusta.kranken.hospital.enums.Gender;

import lombok.Data;

@Data
public class PatientRequest {

	private String name;

	private Gender gender;

	private String email;

	private long phoneNumber;

	private LocalDate dateOfBirth;

	private AddressRequest address;
}
