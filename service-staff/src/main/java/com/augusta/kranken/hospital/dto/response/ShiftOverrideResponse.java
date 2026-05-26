package com.augusta.kranken.hospital.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ShiftOverrideResponse {

	private String shiftOverrideId;

	private String shiftId;

	private String staffId;

	private LocalDate date;

	private String reason;

	private LocalDateTime createdAt;
}
