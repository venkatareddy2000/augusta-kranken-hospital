package com.augusta.kranken.hospital.dto;

import com.augusta.kranken.hospital.enums.Category;
import com.augusta.kranken.hospital.enums.ServiceName;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BillItemPdfData {

	private ServiceName service;

	private Category category;

	private int quantity;

	private double rate;

	private double amount;

}
