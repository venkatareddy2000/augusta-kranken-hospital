package com.augusta.kranken.hospital.service;

import com.augusta.kranken.hospital.dto.request.StaffRequest;
import com.augusta.kranken.hospital.dto.response.StaffResponse;

public interface StaffService {

	StaffResponse createStaff(StaffRequest staffRequest);

	StaffResponse getStaffById(String staffId);

	void deleteStaffById(String staffId);

	StaffResponse updateStaffById(String staffId, StaffRequest staffRequest);

	Boolean isStaffAvailable(String staffId);

}
