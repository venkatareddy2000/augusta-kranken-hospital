package com.augusta.kranken.hospital.dto.response;

import java.time.LocalDate;

import com.augusta.kranken.hospital.enums.Department;
import com.augusta.kranken.hospital.enums.Gender;
import com.augusta.kranken.hospital.enums.Role;
import com.augusta.kranken.hospital.enums.Status;

import lombok.Data;

@Data
public class StaffResponse {

	private String id;

	private String firstName;

	private String lastName;

	private Gender gender;

	private String email;

	private long phoneNumber;

	private AddressResponse address;

	private Role role;

	private Department department;

	private Status status;

	private LocalDate dateOfJoining;

	private int experience;
}
