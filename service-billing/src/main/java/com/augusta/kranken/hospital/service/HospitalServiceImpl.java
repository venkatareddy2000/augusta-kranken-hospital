package com.augusta.kranken.hospital.service;

import org.springframework.stereotype.Service;

import com.augusta.kranken.hospital.dao.HospitalRepository;
import com.augusta.kranken.hospital.dto.HospitalPdfData;
import com.augusta.kranken.hospital.dto.request.HospitalRequest;
import com.augusta.kranken.hospital.dto.request.HospitalResponse;
import com.augusta.kranken.hospital.enums.IdPrefix;
import com.augusta.kranken.hospital.exception.custom.HospitalNotFoundException;
import com.augusta.kranken.hospital.mapper.HospitalMapper;
import com.augusta.kranken.hospital.model.Hospital;
import com.augusta.kranken.hospital.util.IdGenerator;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class HospitalServiceImpl implements HospitalService {

	private HospitalRepository hospitalRepository;

	private IdGenerator idGenerator;

	private HospitalMapper hospitalMapper;

	public HospitalServiceImpl(HospitalRepository hospitalRepository, IdGenerator idGenerator,
			HospitalMapper hospitalMapper) {
		this.hospitalRepository = hospitalRepository;
		this.idGenerator = idGenerator;
		this.hospitalMapper = hospitalMapper;
	}

	@Override
	public HospitalResponse create(HospitalRequest hospitalReqeust) {

		String hospitalId = idGenerator.generateId(IdPrefix.HOSPITAL);

		Hospital hospital = hospitalMapper.toHospitalEntity(hospitalReqeust);

		hospital.setId(hospitalId);

		Hospital savedHospital = hospitalRepository.save(hospital);

		HospitalResponse hospitalResponse = hospitalMapper.toHospitalResponse(savedHospital);

		return hospitalResponse;
	}

	@Override
	public HospitalResponse getHospitalById(String hospitalId) {

		log.info("Fetching the hospital details from database with Id : " + hospitalId);

		Hospital hospital = hospitalRepository.findById(hospitalId)
				.orElseThrow(() -> new HospitalNotFoundException("Invalid hospital Id : " + hospitalId));

		HospitalResponse hospitalResponse = hospitalMapper.toHospitalResponse(hospital);

		return hospitalResponse;
	}

	@Override
	public void deleteHospitalById(String hospitalId) {

		log.info("Received the request to delete hospital with Id : " + hospitalId);

		hospitalRepository.deleteById(hospitalId);

		log.info("Successfully delete the hospital");
	}

	@Override
	public HospitalResponse updateHospitalById(String hospitalId, HospitalRequest hospitalReqeust) {

		log.info("Received the request to update hospital details with Id : " + hospitalId);

		Hospital hospital = hospitalRepository.findById(hospitalId)
				.orElseThrow(() -> new HospitalNotFoundException("Invalid hospital Id : " + hospitalId));

		hospitalMapper.updateHospital(hospitalReqeust, hospital);

		Hospital savedHospital = hospitalRepository.save(hospital);

		HospitalResponse hospitalResponse = hospitalMapper.toHospitalResponse(savedHospital);

		return hospitalResponse;
	}

	@Override
	public HospitalPdfData getHospitalDetails() {

		Hospital hospital = hospitalRepository.findFirstBy()
				.orElseThrow(() -> new RuntimeException("No hospitals found"));

		return HospitalPdfData.builder().name(hospital.getName()).address(hospital.getAddress())
				.phone(hospital.getPhoneNumber()).email(hospital.getEmail()).licenseNumber(hospital.getLicenseNumber())
				.build();
	}

}
