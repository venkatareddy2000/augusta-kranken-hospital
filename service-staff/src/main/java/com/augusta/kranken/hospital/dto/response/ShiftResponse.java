package com.augusta.kranken.hospital.dto.response;

import java.time.LocalDateTime;
import java.time.LocalTime;

import com.augusta.kranken.hospital.enums.ShiftName;

import lombok.Data;

@Data
public class ShiftResponse {

	private String shiftId;

	private ShiftName shiftName;

	private LocalTime startTime;

	private LocalTime endTime;

	private LocalDateTime createdAt;
}
