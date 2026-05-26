package com.augusta.kranken.hospital.exception.custom;

public class DoctorOnLeaveException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public DoctorOnLeaveException(String message) {
		super(message);
	}

}
