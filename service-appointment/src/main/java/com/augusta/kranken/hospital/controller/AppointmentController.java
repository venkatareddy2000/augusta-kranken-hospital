package com.augusta.kranken.hospital.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.augusta.kranken.hospital.dto.request.AppointmentRequest;
import com.augusta.kranken.hospital.dto.response.AppointmentResponse;
import com.augusta.kranken.hospital.service.AppointmentService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/appointment")
@Slf4j
public class AppointmentController {

	private AppointmentService appointmentService;

	public AppointmentController(AppointmentService appointmentService) {
		this.appointmentService = appointmentService;
	}

	@PostMapping
	public ResponseEntity<AppointmentResponse> createAppointment(@RequestBody AppointmentRequest appointmentRequest) {
		log.info("Received the request to create an appointment with patient ID : {} and doctor ID : {}",
				appointmentRequest.getPatientId(), appointmentRequest.getStaffId());
		AppointmentResponse appointmentResponse = appointmentService.bookAppointment(appointmentRequest);
		return ResponseEntity.ok(appointmentResponse);
	}

	@GetMapping("/appointmentId/{appointmentId}")
	public ResponseEntity<AppointmentResponse> getAppointmentByAppointmentId(@PathVariable String appointmentId) {
		log.info("Received the request to get appointment details with ID : {}", appointmentId);
		AppointmentResponse appointmentResponse = appointmentService.getAppointmentById(appointmentId);
		return ResponseEntity.ok(appointmentResponse);
	}

	@DeleteMapping("/appointmentId/{appointmentId}")
	public ResponseEntity<String> deleteAppointmentByAppointmentId(@PathVariable String appointmentId) {
		log.info("Received the request to delete appointment details with ID : {}", appointmentId);
		appointmentService.deleteAppointmentById(appointmentId);
		return ResponseEntity.ok("Appointment deleted successfully!!");
	}

	@GetMapping("/appointmentId/{appointmentId}/cancel")
	public ResponseEntity<String> cancelAppointment(@PathVariable String appointmentId) {
		log.info("Received the request to cancel the appointment with ID : {}", appointmentId);
		appointmentService.cancelAppointment(appointmentId);
		return ResponseEntity.ok("Appointment cancelled successfully!!");
	}

	@GetMapping("/staffId/{staffId}/date/{date}")
	public ResponseEntity<List<AppointmentResponse>> getAppointments(@PathVariable String staffId,
			@PathVariable LocalDate date) {
		log.info("Received request to fetch appointments with staff ID : {} on {}", staffId, date);
		List<AppointmentResponse> appointments = appointmentService.getAppointments(staffId, date);
		return ResponseEntity.ok(appointments);
	}
}
