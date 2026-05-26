package com.augusta.kranken.hospital.dto.request;

import java.util.List;

import lombok.Data;

@Data
public class BillRequest {

	private String patientId;

	private List<BillItemRequest> services;
}
