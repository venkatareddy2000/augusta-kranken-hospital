package com.augusta.kranken.hospital.model;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;

import com.augusta.kranken.hospital.enums.Department;
import com.augusta.kranken.hospital.enums.Gender;
import com.augusta.kranken.hospital.enums.Role;
import com.augusta.kranken.hospital.enums.Status;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "staff")
@Data
public class Staff {

	@Id
	@Column(name = "staff_id", nullable = false, unique = true)
	private String id;

	@Column(nullable = false)
	private String firstName;

	@Column(nullable = false)
	private String lastName;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Gender gender;

	@Column(nullable = false)
	private String email;

	@Column(nullable = false, length = 15)
	private long phoneNumber;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "address_id", referencedColumnName = "id")
	private Address address;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Role role;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Department department;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Status status;

	@CreationTimestamp
	@Column(updatable = false)
	private LocalDate dateOfJoining;

	@Column(nullable = false)
	private int experience;

}
