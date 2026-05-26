package com.augusta.kranken.hospital.service;

import org.springframework.stereotype.Service;

import com.augusta.kranken.hospital.dao.ShiftRepository;
import com.augusta.kranken.hospital.dto.request.ShiftRequest;
import com.augusta.kranken.hospital.dto.response.ShiftResponse;
import com.augusta.kranken.hospital.enums.IdPrefix;
import com.augusta.kranken.hospital.exception.custom.ShiftNotFoundException;
import com.augusta.kranken.hospital.mapper.ShiftMapper;
import com.augusta.kranken.hospital.model.Shift;
import com.augusta.kranken.hospital.util.IdGenerator;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ShiftServiceImpl implements ShiftService {

	private ShiftRepository shiftRepository;

	private IdGenerator idGenerator;

	private ShiftMapper shiftMapper;

	public ShiftServiceImpl(ShiftRepository shiftRepository, IdGenerator idGenerator, ShiftMapper shiftMapper) {
		this.shiftRepository = shiftRepository;
		this.idGenerator = idGenerator;
		this.shiftMapper = shiftMapper;
	}

	@Override
	public ShiftResponse createShift(ShiftRequest shiftRequest) {
		log.info("Generating Id for the shift : {}", shiftRequest.getShiftName());
		String generatedShiftId = idGenerator.generateId(IdPrefix.SHIFT);

		Shift shift = shiftMapper.toShiftEntity(shiftRequest);

		shift.setShiftId(generatedShiftId);

		Shift savedShift = shiftRepository.save(shift);

		ShiftResponse shiftResponse = shiftMapper.toShiftResponse(savedShift);

		return shiftResponse;
	}

	@Override
	public ShiftResponse getShiftResponseById(String shiftId) {
		log.info("Fetching the details from database with shift ID : {}", shiftId);
		Shift shift = shiftRepository.findById(shiftId)
				.orElseThrow(() -> new ShiftNotFoundException("Invalid shift id"));
		return shiftMapper.toShiftResponse(shift);
	}

	@Override
	public ShiftResponse updateShifyById(String shiftId, ShiftRequest shiftRequest) {
		log.info("Fetching the details from database with shift ID : {}", shiftId);
		Shift shift = shiftRepository.findById(shiftId)
				.orElseThrow(() -> new ShiftNotFoundException("Invalid shift id"));
		shiftMapper.updateShift(shiftRequest, shift);
		Shift savedShift = shiftRepository.save(shift);
		return shiftMapper.toShiftResponse(savedShift);
	}

	@Override
	public void deleteShiftById(String shiftId) {
		log.info("Fetching the details from database with shift ID : {}", shiftId);
		Shift shift = shiftRepository.findById(shiftId)
				.orElseThrow(() -> new ShiftNotFoundException("Invalid shift id"));
		shiftRepository.delete(shift);
		log.info("Shift deleted successfully!!");
	}

}
