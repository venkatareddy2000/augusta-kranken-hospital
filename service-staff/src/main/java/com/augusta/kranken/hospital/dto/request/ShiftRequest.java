package com.augusta.kranken.hospital.dto.request;

import java.time.LocalTime;

import com.augusta.kranken.hospital.enums.ShiftName;

import lombok.Data;

@Data
public class ShiftRequest {

	private ShiftName shiftName;

	private LocalTime startTime;

	private LocalTime endTime;
}
