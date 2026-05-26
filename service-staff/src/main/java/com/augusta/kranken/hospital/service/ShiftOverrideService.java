package com.augusta.kranken.hospital.service;

import java.time.LocalDate;
import java.util.Optional;

import com.augusta.kranken.hospital.dto.request.ShiftOverrideRequest;
import com.augusta.kranken.hospital.dto.response.ShiftOverrideResponse;
import com.augusta.kranken.hospital.model.ShiftOverride;

public interface ShiftOverrideService {

	ShiftOverrideResponse createShiftOverride(ShiftOverrideRequest shiftOverrideRequest);

	ShiftOverrideResponse getShiftOverrideById(String overrideId);

	ShiftOverrideResponse updateShiftOverrideById(String overrideId, ShiftOverrideRequest shiftOverrideRequest);

	void deleteShiftOverrideById(String overrideId);

	Optional<ShiftOverride> getShiftTimings(String staffId, LocalDate date);

}
