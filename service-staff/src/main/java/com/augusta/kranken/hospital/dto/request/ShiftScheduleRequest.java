package com.augusta.kranken.hospital.dto.request;

import java.time.LocalDate;

import lombok.Data;

@Data
public class ShiftScheduleRequest {

	private String shiftId;

	private String staffId;

	private LocalDate startDate;

	private LocalDate endDate;

}
