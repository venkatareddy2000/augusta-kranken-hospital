package com.augusta.kranken.hospital.service;

import java.time.LocalDate;
import java.util.Map;

import com.augusta.kranken.hospital.dto.request.LeaveRequest;
import com.augusta.kranken.hospital.dto.response.LeaveResponse;
import com.augusta.kranken.hospital.enums.EmailType;

public interface LeaveService {

	LeaveResponse createLeaveRequest(LeaveRequest leaveRequest);

	LeaveResponse approveLeave(String leaveId);

	LeaveResponse getLeaveDetails(String leaveId);

	LeaveResponse cancelLeave(String leaveId);

	String sendLeaveEmail(String staffEmailId, EmailType emailType, Map<String, Object> data);

	Boolean checkIfStaffIsAvailable(String staffId, LocalDate date);

}
