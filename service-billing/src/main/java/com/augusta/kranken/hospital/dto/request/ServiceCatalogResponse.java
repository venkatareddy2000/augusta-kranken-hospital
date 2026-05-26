package com.augusta.kranken.hospital.dto.request;

import java.time.LocalDateTime;

import com.augusta.kranken.hospital.enums.Category;
import com.augusta.kranken.hospital.enums.ServiceName;

import lombok.Data;

@Data
public class ServiceCatalogResponse {

	private String id;

	private ServiceName service;

	private Category category;

	private double rate;

	private LocalDateTime createdAt;

	private LocalDateTime updatedAt;

}
