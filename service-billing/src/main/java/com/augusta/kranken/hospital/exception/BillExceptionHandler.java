package com.augusta.kranken.hospital.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.augusta.kranken.hospital.exception.custom.BillNotFoundException;
import com.augusta.kranken.hospital.exception.response.ErrorResponse;

@RestControllerAdvice
public class BillExceptionHandler {

	@ExceptionHandler(BillNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleBillNotFoundException(BillNotFoundException billNotFoundException) {
		ErrorResponse errorResponse = ErrorResponse.builder().timeStamp(LocalDateTime.now())
				.status(HttpStatus.NOT_FOUND.value()).error("NOT_FOUND").message(billNotFoundException.getMessage())
				.build();
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
	}
}
