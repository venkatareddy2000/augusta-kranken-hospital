package com.augusta.kranken.hospital.dto.response;

import lombok.Data;

@Data
public class AddressResponse {

	private String houseNumber;

	private String street;

	private int pincode;

	private String city;

	private String state;

	private String country;
}
