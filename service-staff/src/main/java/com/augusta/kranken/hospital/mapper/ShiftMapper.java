package com.augusta.kranken.hospital.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import com.augusta.kranken.hospital.dto.request.ShiftRequest;
import com.augusta.kranken.hospital.dto.response.ShiftResponse;
import com.augusta.kranken.hospital.model.Shift;

@Mapper(componentModel = "spring")
public interface ShiftMapper {

	Shift toShiftEntity(ShiftRequest shiftRequest);

	ShiftResponse toShiftResponse(Shift shift);

	void updateShift(ShiftRequest shiftRequest, @MappingTarget Shift shift);
}
