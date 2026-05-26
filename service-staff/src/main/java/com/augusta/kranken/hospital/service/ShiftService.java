package com.augusta.kranken.hospital.service;

import com.augusta.kranken.hospital.dto.request.ShiftRequest;
import com.augusta.kranken.hospital.dto.response.ShiftResponse;

public interface ShiftService {

	ShiftResponse createShift(ShiftRequest shiftRequest);

	ShiftResponse getShiftResponseById(String shiftId);

	ShiftResponse updateShifyById(String shiftId, ShiftRequest shiftRequest);

	void deleteShiftById(String shiftId);

}
