package com.augusta.kranken.hospital.dto.request;

import com.augusta.kranken.hospital.enums.Department;
import com.augusta.kranken.hospital.enums.Gender;
import com.augusta.kranken.hospital.enums.Role;
import com.augusta.kranken.hospital.enums.Status;

import lombok.Data;

@Data
public class StaffRequest {

	private String firstName;

	private String lastName;

	private Gender gender;

	private String email;

	private long phoneNumber;

	private AddressRequest address;

	private Role role;

	private Department department;

	private Status status;

	private int experience;
}
