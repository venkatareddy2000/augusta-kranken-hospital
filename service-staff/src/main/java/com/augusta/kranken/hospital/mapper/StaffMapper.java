package com.augusta.kranken.hospital.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import com.augusta.kranken.hospital.dto.request.StaffRequest;
import com.augusta.kranken.hospital.dto.response.StaffResponse;
import com.augusta.kranken.hospital.model.Staff;

@Mapper(componentModel = "spring")
public interface StaffMapper {

	Staff toStaffEntity(StaffRequest staffRequest);

	StaffResponse toStaffResponse(Staff staff);

	void updateStaff(StaffRequest staffRequest, @MappingTarget Staff staff);
}
