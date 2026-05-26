package com.augusta.kranken.hospital.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.augusta.kranken.hospital.exception.custom.DoctorOnLeaveException;
import com.augusta.kranken.hospital.exception.custom.InvalidSlotException;
import com.augusta.kranken.hospital.exception.custom.PatientNotFoundException;
import com.augusta.kranken.hospital.exception.custom.SlotAlreadyBookedException;
import com.augusta.kranken.hospital.exception.custom.StaffNotFoundException;
import com.augusta.kranken.hospital.exception.response.ErrorResponse;

@RestControllerAdvice
public class AppointmentExceptionHandler {

	@ExceptionHandler(StaffNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleStaffNotFoundException(StaffNotFoundException staffNotFoundException) {
		ErrorResponse errorResponse = ErrorResponse.builder().timeStamp(LocalDateTime.now())
				.status(HttpStatus.NOT_FOUND.value()).error("NOT_FOUND").message(staffNotFoundException.getMessage())
				.build();
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
	}

	@ExceptionHandler(PatientNotFoundException.class)
	public ResponseEntity<ErrorResponse> handlePatientNotFoundException(
			PatientNotFoundException patientNotFoundException) {
		ErrorResponse errorResponse = ErrorResponse.builder().timeStamp(LocalDateTime.now())
				.status(HttpStatus.NOT_FOUND.value()).error("NOT_FOUND").message(patientNotFoundException.getMessage())
				.build();
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
	}

	@ExceptionHandler(DoctorOnLeaveException.class)
	public ResponseEntity<ErrorResponse> handledoctorOnLeaveException(DoctorOnLeaveException doctorOnLeaveException) {
		ErrorResponse errorResponse = ErrorResponse.builder().timeStamp(LocalDateTime.now())
				.status(HttpStatus.CONFLICT.value()).error("CONFLICT").message(doctorOnLeaveException.getMessage())
				.build();
		return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
	}

	@ExceptionHandler(SlotAlreadyBookedException.class)
	public ResponseEntity<ErrorResponse> handleSlotAlreadyBookedException(
			SlotAlreadyBookedException slotAlreadyBookedException) {
		ErrorResponse errorResponse = ErrorResponse.builder().timeStamp(LocalDateTime.now())
				.status(HttpStatus.CONFLICT.value()).error("CONFLICT").message(slotAlreadyBookedException.getMessage())
				.build();
		return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
	}

	@ExceptionHandler(InvalidSlotException.class)
	public ResponseEntity<ErrorResponse> handleInvalidSlotException(InvalidSlotException invalidSlotException) {
		ErrorResponse errorResponse = ErrorResponse.builder().timeStamp(LocalDateTime.now())
				.status(HttpStatus.BAD_REQUEST.value()).error("BAD_REQUEST").message(invalidSlotException.getMessage())
				.build();
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
	}
}
