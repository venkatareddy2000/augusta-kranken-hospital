package com.augusta.kranken.hospital.service;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.augusta.kranken.hospital.dao.ShiftRepository;
import com.augusta.kranken.hospital.dao.ShiftScheduleRepository;
import com.augusta.kranken.hospital.dao.StaffRepository;
import com.augusta.kranken.hospital.dto.request.ShiftScheduleRequest;
import com.augusta.kranken.hospital.dto.response.ShiftScheduleResponse;
import com.augusta.kranken.hospital.dto.response.ShiftTimingsResponse;
import com.augusta.kranken.hospital.enums.IdPrefix;
import com.augusta.kranken.hospital.exception.custom.ShiftNotFoundException;
import com.augusta.kranken.hospital.exception.custom.ShiftScheduleNotFoundException;
import com.augusta.kranken.hospital.exception.custom.StaffNotFoundException;
import com.augusta.kranken.hospital.mapper.ShiftScheduleMapper;
import com.augusta.kranken.hospital.model.Shift;
import com.augusta.kranken.hospital.model.ShiftOverride;
import com.augusta.kranken.hospital.model.ShiftSchedule;
import com.augusta.kranken.hospital.model.Staff;
import com.augusta.kranken.hospital.util.IdGenerator;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ShiftScheduleServiceImpl implements ShiftScheduleService {

	private ShiftScheduleRepository shiftScheduleRepository;

	private IdGenerator idGenerator;

	private ShiftScheduleMapper shiftScheduleMapper;

	private ShiftRepository shiftRepository;

	private StaffRepository staffRepository;

	private ShiftOverrideService shiftOverrideService;

	public ShiftScheduleServiceImpl(ShiftScheduleRepository shiftScheduleRepository, IdGenerator idGenerator,
			ShiftScheduleMapper shiftScheduleMapper, ShiftRepository shiftRepository, StaffRepository staffRepository,
			ShiftOverrideService shiftOverrideService) {
		this.shiftScheduleRepository = shiftScheduleRepository;
		this.idGenerator = idGenerator;
		this.shiftScheduleMapper = shiftScheduleMapper;
		this.staffRepository = staffRepository;
		this.shiftRepository = shiftRepository;
		this.shiftOverrideService = shiftOverrideService;
	}

	@Override
	public ShiftScheduleResponse createShiftSchedule(ShiftScheduleRequest shiftScheduleRequest) {
		Shift shift = shiftRepository.findById(shiftScheduleRequest.getShiftId())
				.orElseThrow(() -> new ShiftNotFoundException("Invalid shift id"));
		Staff staff = staffRepository.findById(shiftScheduleRequest.getStaffId())
				.orElseThrow(() -> new StaffNotFoundException("Invalid staff Id"));
		log.info("Generating Id for the schedule with shift ID  : {}", shiftScheduleRequest.getShiftId());
		String generatedScheduleId = idGenerator.generateId(IdPrefix.SHIFT_SCHEDULE);

		ShiftSchedule shiftSchedule = shiftScheduleMapper.toShiftScheduleEntity(shiftScheduleRequest);

		shiftSchedule.setScheduleId(generatedScheduleId);
		shiftSchedule.setStaff(staff);
		shiftSchedule.setShift(shift);

		ShiftSchedule savedShiftSchedule = shiftScheduleRepository.save(shiftSchedule);

		return shiftScheduleMapper.toShiftScheduleResponse(savedShiftSchedule);
	}

	@Override
	public ShiftScheduleResponse getShiftScheduleById(String shiftScheduleId) {
		log.info("Fetching the details from database with schedule ID : {}", shiftScheduleId);
		ShiftSchedule shiftSchedule = shiftScheduleRepository.findById(shiftScheduleId)
				.orElseThrow(() -> new ShiftScheduleNotFoundException("Invalid schedule id"));
		return shiftScheduleMapper.toShiftScheduleResponse(shiftSchedule);
	}

	@Override
	public ShiftScheduleResponse updateShiftScheduleById(String shiftScheduleId,
			ShiftScheduleRequest shiftScheduleRequest) {
		log.info("Fetching the details from database with schedule ID : {}", shiftScheduleId);
		ShiftSchedule shiftSchedule = shiftScheduleRepository.findById(shiftScheduleId)
				.orElseThrow(() -> new ShiftScheduleNotFoundException("Invalid shift id"));
		Shift shift = shiftRepository.findById(shiftScheduleRequest.getShiftId())
				.orElseThrow(() -> new ShiftNotFoundException("Invalid shift id"));
		Staff staff = staffRepository.findById(shiftScheduleRequest.getStaffId())
				.orElseThrow(() -> new StaffNotFoundException("Invalid staff Id"));
		shiftSchedule.setShift(shift);
		shiftSchedule.setStaff(staff);
		shiftScheduleMapper.updateShiftSchedule(shiftScheduleRequest, shiftSchedule);
		ShiftSchedule savedShiftSchedule = shiftScheduleRepository.save(shiftSchedule);
		return shiftScheduleMapper.toShiftScheduleResponse(savedShiftSchedule);
	}

	@Override
	public void deleteShiftScheduleById(String shiftScheduleId) {
		log.info("Fetching the details from database with schedule ID : {}", shiftScheduleId);
		ShiftSchedule shiftSchedule = shiftScheduleRepository.findById(shiftScheduleId)
				.orElseThrow(() -> new ShiftScheduleNotFoundException("Invalid schedule id"));
		shiftScheduleRepository.delete(shiftSchedule);
		log.info("Shift schedule deleted successfully!!");
	}

	@Override
	public ShiftTimingsResponse getShiftTimings(String staffId, LocalDate date) {
		ShiftTimingsResponse shiftTimingsResponse = new ShiftTimingsResponse();
		Optional<ShiftOverride> shiftOverride = shiftOverrideService.getShiftTimings(staffId, date);
		if (shiftOverride.isPresent()) {
			shiftTimingsResponse.setStartTime(shiftOverride.get().getShift().getStartTime());
			shiftTimingsResponse.setEndTime(shiftOverride.get().getShift().getEndTime());
		} else {
			Optional<ShiftSchedule> shiftSchedule = shiftScheduleRepository
					.findByStaff_IdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(staffId, date, date);
			if (shiftSchedule.isPresent()) {
				shiftTimingsResponse.setStartTime(shiftSchedule.get().getShift().getStartTime());
				shiftTimingsResponse.setEndTime(shiftSchedule.get().getShift().getEndTime());
			}
		}
		return shiftTimingsResponse;
	}
}
