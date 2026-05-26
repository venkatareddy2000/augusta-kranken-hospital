package com.augusta.kranken.hospital.enums;

public enum EmailType {
	LEAVE_APPROVED("Leave Approved"), LEAVE_REJECTED("Leave Rejected"), APPOINTMENT_CONFIRMED("Appointment Confirmed"),
	APPOINTMENT_CANCELLED("Appointment Cancelled");

	private String subject;

	EmailType(String subject) {
		this.subject = subject;
	}

	public String getSubject() {
		return this.subject;
	}
}
