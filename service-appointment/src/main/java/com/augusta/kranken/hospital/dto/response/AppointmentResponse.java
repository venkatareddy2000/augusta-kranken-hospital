package com.augusta.kranken.hospital.dto.response;

import java.time.LocalDate;
import java.time.LocalTime;

import com.augusta.kranken.hospital.enums.AppointmentStatus;

import lombok.Data;

@Data
public class AppointmentResponse {

	private String appointmentId;

	private String patientId;

	private String staffId;

	private LocalDate appointmentDate;

	private LocalTime appointmentStartTime;

	private LocalTime appointmentEndTime;

	private AppointmentStatus status;

}
