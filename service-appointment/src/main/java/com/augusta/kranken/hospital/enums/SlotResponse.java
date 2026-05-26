package com.augusta.kranken.hospital.enums;

import java.time.LocalTime;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SlotResponse {

	private LocalTime startTime;

	private LocalTime endTime;

}
