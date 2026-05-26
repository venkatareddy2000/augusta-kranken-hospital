package com.augusta.kranken.hospital.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.augusta.kranken.hospital.exception.custom.LeaveAlreadyApprovedException;
import com.augusta.kranken.hospital.exception.custom.LeaveAlreadyCancelledException;
import com.augusta.kranken.hospital.exception.custom.LeaveNotFoundException;
import com.augusta.kranken.hospital.exception.response.ErrorResponse;

@RestControllerAdvice
public class LeaveExceptionHandler {

	@ExceptionHandler(LeaveNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleLeaveNotFoundException(LeaveNotFoundException leaveNotFoundException) {
		ErrorResponse errorResponse = ErrorResponse.builder().timeStamp(LocalDateTime.now())
				.status(HttpStatus.NOT_FOUND.value()).error("NOT_FOUND").message(leaveNotFoundException.getMessage())
				.build();
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
	}

	@ExceptionHandler(LeaveAlreadyApprovedException.class)
	public ResponseEntity<ErrorResponse> handleLeaveAlreadyApprovedException(
			LeaveAlreadyApprovedException leaveAlreadyApprovedException) {
		ErrorResponse errorResponse = ErrorResponse.builder().timeStamp(LocalDateTime.now())
				.status(HttpStatus.BAD_REQUEST.value()).error("BAD_REQUEST")
				.message(leaveAlreadyApprovedException.getMessage()).build();
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
	}

	@ExceptionHandler(LeaveAlreadyCancelledException.class)
	public ResponseEntity<ErrorResponse> handleLeaveAlreadyCancelledException(
			LeaveAlreadyCancelledException leaveAlreayCancelledException) {
		ErrorResponse errorResponse = ErrorResponse.builder().timeStamp(LocalDateTime.now())
				.status(HttpStatus.BAD_REQUEST.value()).error("BAD_REQUEST")
				.message(leaveAlreayCancelledException.getMessage()).build();
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
	}
}
