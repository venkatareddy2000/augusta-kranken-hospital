package com.augusta.kranken.hospital.enums;

public enum IdPrefix {
	STAFF("STF"), LEAVE("LEV"), SHIFT("SHF"), SHIFT_SCHEDULE("SHS"), SHIFT_OVERRIDE("SHO");

	private final String prefix;

	IdPrefix(String prefix) {
		this.prefix = prefix;
	}

	public String getPrefix() {
		return prefix;
	}
}
