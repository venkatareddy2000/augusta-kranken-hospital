package com.augusta.kranken.hospital.dto.request;

import lombok.Data;

@Data
public class AddressRequest {
	
	private String houseNumber;
	
	private String street;
	
	private int pincode;
	
	private String city;
	
	private String state;
	
	private String country;
}
