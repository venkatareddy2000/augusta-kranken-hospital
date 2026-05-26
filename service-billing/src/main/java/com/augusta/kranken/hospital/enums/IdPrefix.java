package com.augusta.kranken.hospital.enums;

public enum IdPrefix {
	HOSPITAL("HPT"), SERVICE_CATALOG("CAT"), BILL("BILL"), BILL_ITEM("ITEM"), INVOICE("INV");

	private final String prefix;

	IdPrefix(String prefix) {
		this.prefix = prefix;
	}

	public String getPrefix() {
		return prefix;
	}
}
