package com.augusta.kranken.hospital.dto.request;

import com.augusta.kranken.hospital.enums.ServiceName;

import lombok.Data;

@Data
public class ServiceCatalogRequest {

	private ServiceName service;

	private double rate;
}
