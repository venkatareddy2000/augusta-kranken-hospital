package com.augusta.kranken.hospital.model;

import java.time.LocalDate;
import java.time.LocalTime;

import com.augusta.kranken.hospital.enums.AppointmentStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "appointment")
@Data
public class Appointment {

	@Id
	@Column(name = "appointment_id", nullable = false, unique = true)
	private String appointmentId;

	@Column(nullable = false)
	private String patientId;

	@Column(nullable = false)
	private String staffId;

	@Column(nullable = false)
	private LocalDate appointmentDate;

	@Column(nullable = false)
	private LocalTime appointmentStartTime;

	@Column(nullable = false)
	private LocalTime appointmentEndTime;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private AppointmentStatus status;

}
