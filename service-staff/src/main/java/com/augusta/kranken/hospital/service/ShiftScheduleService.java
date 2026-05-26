package com.augusta.kranken.hospital.service;

import java.time.LocalDate;

import com.augusta.kranken.hospital.dto.request.ShiftScheduleRequest;
import com.augusta.kranken.hospital.dto.response.ShiftScheduleResponse;
import com.augusta.kranken.hospital.dto.response.ShiftTimingsResponse;

public interface ShiftScheduleService {

	ShiftScheduleResponse createShiftSchedule(ShiftScheduleRequest shiftScheduleRequest);

	ShiftScheduleResponse getShiftScheduleById(String scheduleId);

	ShiftScheduleResponse updateShiftScheduleById(String scheduleId, ShiftScheduleRequest shiftScheduleRequest);

	void deleteShiftScheduleById(String scheduleId);

	ShiftTimingsResponse getShiftTimings(String staffId, LocalDate date);

}
