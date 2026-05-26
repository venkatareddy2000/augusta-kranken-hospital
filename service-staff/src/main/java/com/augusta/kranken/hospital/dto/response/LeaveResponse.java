package com.augusta.kranken.hospital.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.augusta.kranken.hospital.enums.LeaveStatus;
import com.augusta.kranken.hospital.enums.LeaveType;

import lombok.Data;

@Data
public class LeaveResponse {

	private String leaveId;

	private String staffId;

	private LocalDate leaveStartDate;

	private LocalDate leaveEndDate;

	private LeaveType leaveType;

	private LeaveStatus status;

	private LocalDateTime createdAt;

	private LocalDateTime updatedAt;

}
