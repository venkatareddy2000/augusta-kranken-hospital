package com.augusta.kranken.hospital.dto.response;

import java.time.LocalTime;

import lombok.Data;

@Data
public class ShiftTimingsResponse {

	private LocalTime startTime;

	private LocalTime endTime;
}
