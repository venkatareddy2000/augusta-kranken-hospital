package com.augusta.kranken.hospital.exception.custom;

public class ShiftScheduleNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public ShiftScheduleNotFoundException(String message) {
		super(message);
	}
}
