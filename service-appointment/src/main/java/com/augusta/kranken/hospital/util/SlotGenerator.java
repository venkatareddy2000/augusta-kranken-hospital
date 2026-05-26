package com.augusta.kranken.hospital.util;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.augusta.kranken.hospital.enums.SlotResponse;

@Component
public class SlotGenerator {

	private static final int SLOT_DURATION = 15;

	public List<SlotResponse> generateSlots(LocalTime startTime, LocalTime endTime) {
		List<SlotResponse> slots = new ArrayList<SlotResponse>();

		LocalTime currentTime = startTime;
		while (currentTime.plusMinutes(SLOT_DURATION).compareTo(endTime) <= 0) {
			LocalTime slotEndTime = currentTime.plusMinutes(SLOT_DURATION);
			slots.add(new SlotResponse(currentTime, slotEndTime));
			currentTime = slotEndTime;
		}
		return slots;
	}
}
