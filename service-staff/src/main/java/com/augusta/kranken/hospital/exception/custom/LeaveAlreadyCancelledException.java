package com.augusta.kranken.hospital.exception.custom;

public class LeaveAlreadyCancelledException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public LeaveAlreadyCancelledException(String message) {
		super(message);
	}

}
