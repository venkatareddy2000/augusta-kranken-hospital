package com.augusta.kranken.hospital.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.augusta.kranken.hospital.dto.request.ShiftOverrideRequest;
import com.augusta.kranken.hospital.dto.response.ShiftOverrideResponse;
import com.augusta.kranken.hospital.model.ShiftOverride;

@Mapper(componentModel = "spring")
public interface ShiftOverrideMapper {

	ShiftOverride toShiftOverrideEntity(ShiftOverrideRequest shiftOverrideRequest);

	@Mapping(source = "shift.shiftId", target = "shiftId")
	@Mapping(source = "staff.id", target = "staffId")
	ShiftOverrideResponse toShiftOverrideResponse(ShiftOverride shiftOverride);

	void updateShiftOverride(ShiftOverrideRequest shiftOverrideRequest, @MappingTarget ShiftOverride shiftOverride);
}
