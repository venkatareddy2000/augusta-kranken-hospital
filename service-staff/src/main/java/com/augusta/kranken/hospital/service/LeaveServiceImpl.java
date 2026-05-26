package com.augusta.kranken.hospital.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.augusta.kranken.hospital.client.EmailClient;
import com.augusta.kranken.hospital.dao.LeaveRepository;
import com.augusta.kranken.hospital.dao.StaffRepository;
import com.augusta.kranken.hospital.dto.request.EmailRequest;
import com.augusta.kranken.hospital.dto.request.LeaveRequest;
import com.augusta.kranken.hospital.dto.response.LeaveResponse;
import com.augusta.kranken.hospital.dto.response.StaffResponse;
import com.augusta.kranken.hospital.enums.EmailType;
import com.augusta.kranken.hospital.enums.IdPrefix;
import com.augusta.kranken.hospital.enums.LeaveStatus;
import com.augusta.kranken.hospital.exception.custom.LeaveAlreadyApprovedException;
import com.augusta.kranken.hospital.exception.custom.LeaveAlreadyCancelledException;
import com.augusta.kranken.hospital.exception.custom.LeaveNotFoundException;
import com.augusta.kranken.hospital.exception.custom.StaffNotFoundException;
import com.augusta.kranken.hospital.mapper.LeaveMapper;
import com.augusta.kranken.hospital.model.Leave;
import com.augusta.kranken.hospital.model.Staff;
import com.augusta.kranken.hospital.util.IdGenerator;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class LeaveServiceImpl implements LeaveService {

	private IdGenerator idGenerator;

	private LeaveMapper leaveMapper;

	private LeaveRepository leaveRepository;

	private StaffService staffService;

	private EmailClient emailClient;

	private StaffRepository staffRepository;

	public LeaveServiceImpl(IdGenerator idGenerator, LeaveMapper leaveMapper, LeaveRepository leaveRepository,
			StaffService staffService, EmailClient emailClient, StaffRepository staffRepository) {
		this.idGenerator = idGenerator;
		this.leaveMapper = leaveMapper;
		this.leaveRepository = leaveRepository;
		this.staffService = staffService;
		this.emailClient = emailClient;
		this.staffRepository = staffRepository;
	}

	@Override
	public LeaveResponse createLeaveRequest(LeaveRequest leaveRequest) {
		Staff staff = staffRepository.findById(leaveRequest.getStaffId())
				.orElseThrow(() -> new StaffNotFoundException("Invalid staff id : " + leaveRequest.getStaffId()));
		String id = idGenerator.generateId(IdPrefix.LEAVE);
		log.info("Generated Id for leave request : {}", id);
		Leave leave = leaveMapper.toEntity(leaveRequest);
		leave.setLeaveId(id);
		leave.setStaff(staff);
		leave.setStatus(LeaveStatus.REQUESTED);
		LocalDateTime now = LocalDateTime.now();
		leave.setCreatedAt(now);
		leave.setUpdatedAt(now);
		Leave savedLeaveRequest = leaveRepository.save(leave);
		log.info("Leave request saved successfully to the database");
		LeaveResponse leaveResponse = leaveMapper.toLeaveResponse(savedLeaveRequest);
		return leaveResponse;
	}

	@Override
	public LeaveResponse approveLeave(String leaveId) {
		log.info("Finding the leave request details with ID : {}", leaveId);
		Leave leave = leaveRepository.findById(leaveId)
				.orElseThrow(() -> new LeaveNotFoundException("Leave not found with ID : " + leaveId));
		if (leave.getStatus() == LeaveStatus.APPROVED) {
			throw new LeaveAlreadyApprovedException("Leaves already approved");
		}

		if (leave.getStatus() == LeaveStatus.CANCELLED) {
			throw new LeaveAlreadyCancelledException("Cancelled leaves cannot be approved");
		}
		leave.setStatus(LeaveStatus.APPROVED);
		leave.setUpdatedAt(LocalDateTime.now());
		Leave savedLeave = leaveRepository.save(leave);
		LeaveResponse leaveResponse = leaveMapper.toLeaveResponse(savedLeave);
		leaveResponse.setStaffId(leave.getStaff().getId());
		StaffResponse staff = staffService.getStaffById(leaveResponse.getStaffId());

		Map<String, Object> data = new HashMap<String, Object>();
		data.put("staffName", staff.getLastName());
		data.put("staffId", leaveResponse.getStaffId());
		data.put("leaveStartDate", leaveResponse.getLeaveStartDate());
		data.put("leaveEndDate", leaveResponse.getLeaveEndDate());
		data.put("leaveType", leaveResponse.getLeaveType());
		if (leaveResponse.getStatus() == LeaveStatus.APPROVED) {
			String notificationServiceResponse = sendLeaveEmail(staff.getEmail(), EmailType.LEAVE_APPROVED, data);
			log.info(notificationServiceResponse);
		}
		return leaveResponse;
	}

	@Override
	public String sendLeaveEmail(String staffEmailId, EmailType emailType, Map<String, Object> data) {
		EmailRequest emailRequest = EmailRequest.builder().to(staffEmailId).emailType(emailType).data(data).build();
		return emailClient.sendEmail(emailRequest).toString();
	}

	@Override
	public LeaveResponse getLeaveDetails(String leaveId) {
		log.info("Finding the leave request details with ID : {}", leaveId);
		Leave leave = leaveRepository.findById(leaveId)
				.orElseThrow(() -> new LeaveNotFoundException("Leave not found with ID : " + leaveId));
		LeaveResponse leaveResponse = leaveMapper.toLeaveResponse(leave);
		leaveResponse.setStaffId(leave.getStaff().getId());
		return leaveResponse;
	}

	@Override
	public LeaveResponse cancelLeave(String leaveId) {
		log.info("Finding the leave request details with ID : {}", leaveId);
		Leave leave = leaveRepository.findById(leaveId)
				.orElseThrow(() -> new LeaveNotFoundException("Leave not found with ID : " + leaveId));

		if (leave.getStatus() == LeaveStatus.CANCELLED) {
			throw new LeaveAlreadyCancelledException("Leave already cancelled");
		}
		leave.setStatus(LeaveStatus.CANCELLED);
		leave.setUpdatedAt(LocalDateTime.now());
		Leave savedLeave = leaveRepository.save(leave);
		LeaveResponse leaveResponse = leaveMapper.toLeaveResponse(savedLeave);
		leaveResponse.setStaffId(savedLeave.getStaff().getId());
		StaffResponse staff = staffService.getStaffById(savedLeave.getStaff().getId());

		Map<String, Object> data = new HashMap<String, Object>();
		data.put("staffName", staff.getLastName());
		data.put("staffId", leaveResponse.getStaffId());
		data.put("leaveStartDate", leaveResponse.getLeaveStartDate());
		data.put("leaveEndDate", leaveResponse.getLeaveEndDate());
		data.put("leaveType", leaveResponse.getLeaveType());
		if (leaveResponse.getStatus() == LeaveStatus.CANCELLED) {
			String notificationServiceResponse = sendLeaveEmail(staff.getEmail(), EmailType.LEAVE_REJECTED, data);
			log.info(notificationServiceResponse);
		}
		return leaveResponse;
	}

	@Override
	public Boolean checkIfStaffIsAvailable(String staffId, LocalDate date) {
		log.info("Finding the leave details by using staff ID : {}", staffId);
		Leave leave = leaveRepository.findByStaffId(staffId);
		LeaveResponse leaveResponse = leaveMapper.toLeaveResponse(leave);
		if (leaveResponse.getStatus() == LeaveStatus.APPROVED) {
			if (!date.isBefore(leaveResponse.getLeaveStartDate()) && !date.isAfter(leaveResponse.getLeaveEndDate())) {
				return true;
			}
		}
		return false;
	}

}
