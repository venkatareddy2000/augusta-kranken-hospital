package com.augusta.kranken.hospital.exception.custom;

public class AppointmentAlreadyCancelledException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public AppointmentAlreadyCancelledException(String message) {
		super(message);
	}
}
