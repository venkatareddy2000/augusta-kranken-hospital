package com.augusta.kranken.hospital.exception.custom;

public class ShiftOverrideNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public ShiftOverrideNotFoundException(String message) {
		super(message);
	}
}
