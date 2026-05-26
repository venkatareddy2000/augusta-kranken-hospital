package com.augusta.kranken.hospital.dto.request;

import com.augusta.kranken.hospital.enums.ServiceName;

import lombok.Data;

@Data
public class BillItemRequest {

	private ServiceName serviceName;

	private int quantity;
}
