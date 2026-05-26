package com.augusta.kranken.hospital.exception.custom;

public class ServiceCatalogNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public ServiceCatalogNotFoundException(String message) {
		super(message);
	}

}
