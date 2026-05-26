package com.augusta.kranken.hospital.util;

public class CacheKeys {

	private static final String PATIENT_PREFIX = "patient:cache:";

	public static String patient(String patientId) {
		return PATIENT_PREFIX + patientId;
	}

}
