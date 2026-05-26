package com.augusta.kranken.hospital.dto.request;

import java.time.LocalDate;
import java.time.LocalTime;

import com.augusta.kranken.hospital.enums.AppointmentStatus;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AppointmentRequest {

	private String patientId;

	private String staffId;

	private LocalDate appointmentDate;

	private LocalTime appointmentStartTime;

	private LocalTime appointmentEndTime;
}
