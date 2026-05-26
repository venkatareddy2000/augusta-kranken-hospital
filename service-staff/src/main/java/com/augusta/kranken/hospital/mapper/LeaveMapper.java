package com.augusta.kranken.hospital.mapper;

import org.mapstruct.Mapper;

import com.augusta.kranken.hospital.dto.request.LeaveRequest;
import com.augusta.kranken.hospital.dto.response.LeaveResponse;
import com.augusta.kranken.hospital.model.Leave;

@Mapper(componentModel = "spring")
public interface LeaveMapper {

	Leave toEntity(LeaveRequest leaveRequest);

	LeaveResponse toLeaveResponse(Leave leave);

}
