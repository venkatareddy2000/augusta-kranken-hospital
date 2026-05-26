package com.augusta.kranken.hospital.dto.request;

import java.time.LocalDate;

import com.augusta.kranken.hospital.enums.LeaveType;

import lombok.Data;

@Data
public class LeaveRequest {

	private String staffId;

	private LocalDate leaveStartDate;

	private LocalDate leaveEndDate;

	private LeaveType leaveType;

}
