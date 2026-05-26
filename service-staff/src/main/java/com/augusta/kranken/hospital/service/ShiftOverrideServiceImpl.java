package com.augusta.kranken.hospital.service;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.augusta.kranken.hospital.dao.ShiftOverrideRepository;
import com.augusta.kranken.hospital.dao.ShiftRepository;
import com.augusta.kranken.hospital.dao.StaffRepository;
import com.augusta.kranken.hospital.dto.request.ShiftOverrideRequest;
import com.augusta.kranken.hospital.dto.response.ShiftOverrideResponse;
import com.augusta.kranken.hospital.enums.IdPrefix;
import com.augusta.kranken.hospital.exception.custom.ShiftNotFoundException;
import com.augusta.kranken.hospital.exception.custom.ShiftOverrideNotFoundException;
import com.augusta.kranken.hospital.exception.custom.StaffNotFoundException;
import com.augusta.kranken.hospital.mapper.ShiftOverrideMapper;
import com.augusta.kranken.hospital.model.Shift;
import com.augusta.kranken.hospital.model.ShiftOverride;
import com.augusta.kranken.hospital.model.Staff;
import com.augusta.kranken.hospital.util.IdGenerator;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ShiftOverrideServiceImpl implements ShiftOverrideService {

	private ShiftOverrideRepository shiftOverrideRepository;

	private IdGenerator idGenerator;

	private ShiftOverrideMapper shiftOverrideMapper;

	private ShiftRepository shiftRepository;

	private StaffRepository staffRepository;

	public ShiftOverrideServiceImpl(ShiftOverrideRepository shiftOverrideRepository, IdGenerator idGenerator,
			ShiftOverrideMapper shiftOverrideMapper, ShiftRepository shiftRepository, StaffRepository staffRepository) {
		this.shiftOverrideRepository = shiftOverrideRepository;
		this.idGenerator = idGenerator;
		this.shiftOverrideMapper = shiftOverrideMapper;
		this.shiftRepository = shiftRepository;
		this.staffRepository = staffRepository;
	}

	@Override
	public ShiftOverrideResponse createShiftOverride(ShiftOverrideRequest shiftOverrideRequest) {
		Shift shift = shiftRepository.findById(shiftOverrideRequest.getShiftId())
				.orElseThrow(() -> new ShiftNotFoundException("Invalid shift id"));
		Staff staff = staffRepository.findById(shiftOverrideRequest.getStaffId())
				.orElseThrow(() -> new StaffNotFoundException("Invalid staff Id"));
		log.info("Generating Id for the override with shift ID  : {}", shiftOverrideRequest.getShiftId());
		String generatedOverrideId = idGenerator.generateId(IdPrefix.SHIFT_OVERRIDE);

		ShiftOverride shiftOverride = shiftOverrideMapper.toShiftOverrideEntity(shiftOverrideRequest);

		shiftOverride.setShiftOverrideId(generatedOverrideId);
		shiftOverride.setShift(shift);
		shiftOverride.setStaff(staff);

		ShiftOverride savedShiftOverride = shiftOverrideRepository.save(shiftOverride);

		ShiftOverrideResponse shiftOverrideResponse = shiftOverrideMapper.toShiftOverrideResponse(savedShiftOverride);

		return shiftOverrideResponse;
	}

	@Override
	public ShiftOverrideResponse getShiftOverrideById(String shiftOverrideId) {
		log.info("Fetching the details from database with override ID : {}", shiftOverrideId);
		ShiftOverride shiftOverride = shiftOverrideRepository.findById(shiftOverrideId)
				.orElseThrow(() -> new ShiftOverrideNotFoundException("Invalid Override id"));
		return shiftOverrideMapper.toShiftOverrideResponse(shiftOverride);
	}

	@Override
	public ShiftOverrideResponse updateShiftOverrideById(String shiftOverrideId,
			ShiftOverrideRequest shiftOverrideRequest) {
		Shift shift = shiftRepository.findById(shiftOverrideRequest.getShiftId())
				.orElseThrow(() -> new ShiftNotFoundException("Invalid shift id"));
		Staff staff = staffRepository.findById(shiftOverrideRequest.getStaffId())
				.orElseThrow(() -> new StaffNotFoundException("Invalid staff Id"));
		log.info("Fetching the details from database with override ID : {}", shiftOverrideId);
		ShiftOverride shiftOverride = shiftOverrideRepository.findById(shiftOverrideId)
				.orElseThrow(() -> new ShiftOverrideNotFoundException("Invalid override id"));
		shiftOverride.setShift(shift);
		shiftOverride.setStaff(staff);
		shiftOverrideMapper.updateShiftOverride(shiftOverrideRequest, shiftOverride);
		ShiftOverride savedShiftOverride = shiftOverrideRepository.save(shiftOverride);
		return shiftOverrideMapper.toShiftOverrideResponse(savedShiftOverride);
	}

	@Override
	public void deleteShiftOverrideById(String shiftOverrideId) {
		log.info("Fetching the details from database with override ID : {}", shiftOverrideId);
		ShiftOverride shiftOverride = shiftOverrideRepository.findById(shiftOverrideId)
				.orElseThrow(() -> new ShiftOverrideNotFoundException("Invalid override id"));
		shiftOverrideRepository.delete(shiftOverride);
		log.info("Shift override deleted successfully!!");
	}

	@Override
	public Optional<ShiftOverride> getShiftTimings(String staffId, LocalDate date) {
		return shiftOverrideRepository.findByStaff_IdAndDate(staffId, date);
	}
}
