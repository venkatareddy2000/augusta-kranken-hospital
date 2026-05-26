package com.augusta.kranken.hospital.dto.request;

import java.time.LocalDate;

import lombok.Data;

@Data
public class ShiftOverrideRequest {

	private String shiftId;

	private String staffId;

	private LocalDate date;

	private String reason;

}
