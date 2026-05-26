package com.augusta.kranken.hospital.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.augusta.kranken.hospital.dto.request.ShiftScheduleRequest;
import com.augusta.kranken.hospital.dto.response.ShiftScheduleResponse;
import com.augusta.kranken.hospital.model.ShiftSchedule;

@Mapper(componentModel = "spring")
public interface ShiftScheduleMapper {

	ShiftSchedule toShiftScheduleEntity(ShiftScheduleRequest shiftScheduleRequest);

	@Mapping(source = "shift.shiftId", target = "shiftId")
	@Mapping(source = "staff.id", target = "staffId")
	ShiftScheduleResponse toShiftScheduleResponse(ShiftSchedule shiftSchedule);

	void updateShiftSchedule(ShiftScheduleRequest shiftScheduleRequest, @MappingTarget ShiftSchedule shiftSchedule);
}
