package com.augusta.kranken.hospital.service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.augusta.kranken.hospital.client.EmailClient;
import com.augusta.kranken.hospital.client.LeaveClient;
import com.augusta.kranken.hospital.client.PatientClient;
import com.augusta.kranken.hospital.client.ShiftScheduleClient;
import com.augusta.kranken.hospital.client.StaffClient;
import com.augusta.kranken.hospital.dao.AppointmentRepository;
import com.augusta.kranken.hospital.dto.request.AppointmentRequest;
import com.augusta.kranken.hospital.dto.request.EmailRequest;
import com.augusta.kranken.hospital.dto.response.AppointmentResponse;
import com.augusta.kranken.hospital.dto.response.PatientResponse;
import com.augusta.kranken.hospital.dto.response.ShiftTimingsResponse;
import com.augusta.kranken.hospital.dto.response.StaffResponse;
import com.augusta.kranken.hospital.enums.EmailType;
import com.augusta.kranken.hospital.enums.IdPrefix;
import com.augusta.kranken.hospital.enums.SlotResponse;
import com.augusta.kranken.hospital.enums.AppointmentStatus;
import com.augusta.kranken.hospital.exception.custom.AppointmentAlreadyCancelledException;
import com.augusta.kranken.hospital.exception.custom.AppointmentNotFoundException;
import com.augusta.kranken.hospital.exception.custom.DoctorOnLeaveException;
import com.augusta.kranken.hospital.exception.custom.InvalidSlotException;
import com.augusta.kranken.hospital.exception.custom.PatientNotFoundException;
import com.augusta.kranken.hospital.exception.custom.SlotAlreadyBookedException;
import com.augusta.kranken.hospital.exception.custom.StaffNotFoundException;
import com.augusta.kranken.hospital.mapper.AppointmentMapper;
import com.augusta.kranken.hospital.model.Appointment;
import com.augusta.kranken.hospital.util.IdGenerator;
import com.augusta.kranken.hospital.util.SlotGenerator;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class AppointmentServiceImpl implements AppointmentService {

	private AppointmentRepository appointmentRepository;

	private PatientClient patientClient;

	private StaffClient staffClient;

	private EmailClient emailClient;

	private LeaveClient leaveClient;

	private ShiftScheduleClient shiftScheduleClient;

	private SlotGenerator slotGenerator;

	private AppointmentMapper appointmentMapper;

	private IdGenerator idGenerator;

	public AppointmentServiceImpl(AppointmentRepository appointmentRepository, PatientClient patientClient,
			StaffClient staffClient, EmailClient emailClient, LeaveClient leaveClient,
			ShiftScheduleClient shiftScheduleClient, SlotGenerator slotGenerator, AppointmentMapper appointmentMapper,
			IdGenerator idGenerator) {
		this.appointmentRepository = appointmentRepository;
		this.patientClient = patientClient;
		this.staffClient = staffClient;
		this.emailClient = emailClient;
		this.leaveClient = leaveClient;
		this.shiftScheduleClient = shiftScheduleClient;
		this.slotGenerator = slotGenerator;
		this.appointmentMapper = appointmentMapper;
		this.idGenerator = idGenerator;
	}

	@Override
	public AppointmentResponse bookAppointment(AppointmentRequest appointmentRequest) {

		PatientResponse isPatientFound = patientClient.getPatientById(appointmentRequest.getPatientId()).getBody();

		StaffResponse isStaffFound = staffClient.getStaffById(appointmentRequest.getStaffId()).getBody();

		Boolean isDoctorAvailable = leaveClient
				.isStaffOnLeave(appointmentRequest.getStaffId(), appointmentRequest.getAppointmentDate()).getBody()
				.booleanValue();

		AppointmentResponse appointmentResponse;

		if (isPatientFound != null) {
			if (isStaffFound != null) {
				if (!isDoctorAvailable) {
					ResponseEntity<ShiftTimingsResponse> shiftTimings = shiftScheduleClient
							.getShiftTimings(appointmentRequest.getStaffId(), appointmentRequest.getAppointmentDate());
					List<SlotResponse> slots = slotGenerator.generateSlots(shiftTimings.getBody().getStartTime(),
							shiftTimings.getBody().getEndTime());
					boolean validSlot = slots.stream()
							.anyMatch(slot -> slot.getStartTime().equals(appointmentRequest.getAppointmentStartTime()));
					if (!validSlot) {
						throw new InvalidSlotException("Invalid slot");
					}
					boolean exists = appointmentRepository.existsByStaffIdAndAppointmentDateAndAppointmentStartTime(
							appointmentRequest.getStaffId(), appointmentRequest.getAppointmentDate(),
							appointmentRequest.getAppointmentStartTime());
					if (exists) {
						throw new SlotAlreadyBookedException("Slot already booked");
					}

					Appointment appointment = appointmentMapper.toAppointmentEntity(appointmentRequest);
					String appointmentId = idGenerator.generateId(IdPrefix.APPOINTMENT);
					appointment.setAppointmentId(appointmentId);
					appointment.setStatus(AppointmentStatus.SCHEDULED);
					Appointment savedAppointment = appointmentRepository.save(appointment);
					appointmentResponse = appointmentMapper.toAppointmentResponse(savedAppointment);
					Map<String, Object> data = new HashMap<String, Object>();
					data.put("patientName", isPatientFound.getName());
					data.put("doctorName", isStaffFound.getLastName());
					data.put("appointmentDate", appointmentRequest.getAppointmentDate());
					data.put("appointmentTime", appointmentRequest.getAppointmentStartTime());
					data.put("status", appointmentResponse.getStatus());
					if (appointmentResponse.getStatus() == AppointmentStatus.SCHEDULED) {
						String notificationResponse = sendEmail(isPatientFound.getEmail(),
								EmailType.APPOINTMENT_CONFIRMED, data);
						log.info(notificationResponse);
					}
				} else {
					throw new DoctorOnLeaveException("Doctor is on leave today");
				}

			} else {
				throw new StaffNotFoundException("Staff not found with ID :" + appointmentRequest.getStaffId());
			}

		} else {
			throw new PatientNotFoundException("Patient not found with ID :" + appointmentRequest.getPatientId());
		}
		return appointmentResponse;
	}

	public String sendEmail(String patientEmailId, EmailType emailType, Map<String, Object> data) {
		EmailRequest emailRequest = EmailRequest.builder().to(patientEmailId).emailType(emailType).data(data).build();
		return emailClient.sendEmail(emailRequest).toString();
	}

	@Override
	public List<AppointmentResponse> getAppointments(String staffId, LocalDate date) {
		log.info("Fetching appointment details");
		List<Appointment> appointments = appointmentRepository.findByStaffIdAndAppointmentDate(staffId, date);
		return appointmentMapper.toAppointmentResponse(appointments);
	}

	@Override
	public AppointmentResponse getAppointmentById(String appointmentId) {
		log.info("Fetching the appointment details from database with appointment Id : {}", appointmentId);
		Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow(
				() -> new AppointmentNotFoundException("Appointment not found with ID : " + appointmentId));
		return appointmentMapper.toAppointmentResponse(appointment);
	}

	@Override
	public void deleteAppointmentById(String appointmentId) {
		log.info("Fetching the appointment details from database with appointment Id : {}", appointmentId);
		appointmentRepository.deleteById(appointmentId);
	}

	@Override
	public void cancelAppointment(String appointmentId) {
		log.info("Getting the appointment details to cancel the appointment");
		Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow(
				() -> new AppointmentNotFoundException("Appointment not found with the given Id : " + appointmentId));
		if (appointment.getStatus() == AppointmentStatus.CANCELLED) {
			throw new AppointmentAlreadyCancelledException("Appointment already cancelled");
		}
		appointment.setStatus(AppointmentStatus.CANCELLED);
		appointmentRepository.save(appointment);
	}

}
