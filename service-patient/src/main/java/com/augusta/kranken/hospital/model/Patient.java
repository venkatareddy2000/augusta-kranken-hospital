package com.augusta.kranken.hospital.model;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;

import com.augusta.kranken.hospital.enums.Gender;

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
@Table(name = "patient")
@Data
public class Patient {

	@Id
	@Column(name = "patient_id", nullable = false, unique = true)
	private String id;

	@Column(nullable = false)
	private String name;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Gender gender;

	@Column(nullable = false)
	private String email;

	@Column(nullable = false, length = 15)
	private long phoneNumber;

	@Column(nullable = false)
	private LocalDate dateOfBirth;

	@CreationTimestamp
	@Column(nullable = false)
	private LocalDate registeredDate;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "address_id", referencedColumnName = "id")
	private Address address;
}
