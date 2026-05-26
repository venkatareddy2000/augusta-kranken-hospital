package com.augusta.kranken.hospital.dto.response;

import java.time.LocalDate;

import com.augusta.kranken.hospital.enums.Gender;

import lombok.Data;

@Data
public class PatientResponse {

	private String id;

	private String name;

	private Gender gender;

	private String email;

	private long phoneNumber;

	private LocalDate dateOfBirth;

	private LocalDate registeredDate;

	private AddressResponse address;

}
