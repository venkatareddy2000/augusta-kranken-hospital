package com.augusta.kranken.hospital.enums;

public enum IdPrefix {
	APPOINTMENT("APT");

	private final String prefix;

	IdPrefix(String prefix) {
		this.prefix = prefix;
	}

	public String getPrefix() {
		return prefix;
	}
}
