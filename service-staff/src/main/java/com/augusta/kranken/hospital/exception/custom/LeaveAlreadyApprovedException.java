package com.augusta.kranken.hospital.exception.custom;

public class LeaveAlreadyApprovedException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public LeaveAlreadyApprovedException(String message) {
		super(message);
	}

}
