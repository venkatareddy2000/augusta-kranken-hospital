package com.augusta.kranken.hospital.exception.custom;

public class HospitalNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public HospitalNotFoundException(String message) {
		super(message);
	}

}
