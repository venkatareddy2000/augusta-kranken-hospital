package com.augusta.kranken.hospital.service;

import java.time.LocalDate;
import java.util.List;

import com.augusta.kranken.hospital.dto.request.AppointmentRequest;
import com.augusta.kranken.hospital.dto.response.AppointmentResponse;

public interface AppointmentService {

	AppointmentResponse bookAppointment(AppointmentRequest appointmentRequest);

	List<AppointmentResponse> getAppointments(String staffId, LocalDate date);

	AppointmentResponse getAppointmentById(String appointmentId);

	void deleteAppointmentById(String appointmentId);

	void cancelAppointment(String appointmentId);
}
