package com.augusta.kranken.hospital.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ShiftScheduleResponse {

	private String scheduleId;

	private String shiftId;

	private String staffId;

	private LocalDate startDate;

	private LocalDate endDate;

	private LocalDateTime createdAt;
}
