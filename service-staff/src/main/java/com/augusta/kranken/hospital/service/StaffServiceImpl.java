package com.augusta.kranken.hospital.service;

import org.springframework.stereotype.Service;

import com.augusta.kranken.hospital.dao.StaffRepository;
import com.augusta.kranken.hospital.dto.request.StaffRequest;
import com.augusta.kranken.hospital.dto.response.StaffResponse;
import com.augusta.kranken.hospital.enums.IdPrefix;
import com.augusta.kranken.hospital.exception.custom.StaffNotFoundException;
import com.augusta.kranken.hospital.mapper.StaffMapper;
import com.augusta.kranken.hospital.model.Staff;
import com.augusta.kranken.hospital.util.IdGenerator;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class StaffServiceImpl implements StaffService {

	private StaffRepository staffRepository;

	private StaffMapper staffMapper;

	private IdGenerator idGenerator;

	public StaffServiceImpl(StaffRepository staffRepository, StaffMapper staffMapper, IdGenerator idGenerator) {
		this.staffRepository = staffRepository;
		this.staffMapper = staffMapper;
		this.idGenerator = idGenerator;
	}

	@Override
	public StaffResponse createStaff(StaffRequest staffRequest) {
		log.info("Generating staff ID for : {}", staffRequest.getLastName());
		String id = idGenerator.generateId(IdPrefix.STAFF);
		Staff staff = staffMapper.toStaffEntity(staffRequest);
		staff.setId(id);
		Staff savedStaff = staffRepository.save(staff);
		StaffResponse staffResponse = staffMapper.toStaffResponse(savedStaff);
		log.info("Returning staff response with ID :{}", id);
		return staffResponse;
	}

	@Override
	public StaffResponse getStaffById(String staffId) {
		log.info("Fetching staff details with ID : {}", staffId);
		Staff staff = staffRepository.findById(staffId)
				.orElseThrow(() -> new StaffNotFoundException("Staff not found with ID: " + staffId));
		StaffResponse staffResponse = staffMapper.toStaffResponse(staff);
		log.info("Returning staff response with ID : {}", staffResponse.getId());
		return staffResponse;
	}

	@Override
	public void deleteStaffById(String staffId) {
		log.info("Fetching the staff details with ID : {}", staffId);
		Staff staff = staffRepository.findById(staffId)
				.orElseThrow(() -> new StaffNotFoundException("Staff not found with ID: " + staffId));
		log.info("Deleting the staff with ID : {}", staffId);
		staffRepository.delete(staff);
	}

	@Override
	public StaffResponse updateStaffById(String staffId, StaffRequest staffRequest) {
		log.info("Fetching the staff details with ID : {}", staffId);
		Staff staff = staffRepository.findById(staffId)
				.orElseThrow(() -> new StaffNotFoundException("Staff not found with ID: " + staffId));
		staffMapper.updateStaff(staffRequest, staff);
		Staff updatedStaff = staffRepository.save(staff);
		log.info("Staff details updated successfully in the database");
		StaffResponse staffResponse = staffMapper.toStaffResponse(updatedStaff);
		return staffResponse;
	}

	@Override
	public Boolean isStaffAvailable(String staffId) {
		Staff patient = staffRepository.findById(staffId)
				.orElseThrow(() -> new StaffNotFoundException("Invalid patient Id"));
		if (patient != null) {
			return true;
		}
		return false;
	}

}
