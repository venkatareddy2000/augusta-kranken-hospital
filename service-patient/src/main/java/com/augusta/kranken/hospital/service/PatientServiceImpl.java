package com.augusta.kranken.hospital.service;

import org.springframework.stereotype.Service;

import com.augusta.kranken.hospital.dao.PatientRepository;
import com.augusta.kranken.hospital.dto.request.PatientRequest;
import com.augusta.kranken.hospital.dto.response.PatientResponse;
import com.augusta.kranken.hospital.enums.IdPrefix;
import com.augusta.kranken.hospital.exception.custom.PatientNotFoundException;
import com.augusta.kranken.hospital.mapper.PatientMapper;
import com.augusta.kranken.hospital.model.Patient;
import com.augusta.kranken.hospital.util.IdGenerator;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class PatientServiceImpl implements PatientService {

	private PatientRepository patientRepository;

	private PatientMapper patientMapper;

	private IdGenerator idGenerator;

	public PatientServiceImpl(PatientRepository patientRepository, PatientMapper patientMapper,
			IdGenerator idGenerator) {
		this.patientRepository = patientRepository;
		this.patientMapper = patientMapper;
		this.idGenerator = idGenerator;
	}

	@Override
	public PatientResponse createPatient(PatientRequest patientRequest) {
		log.info("Generating patient ID for : {}", patientRequest.getName());
		String id = idGenerator.generateId(IdPrefix.PATIENT);
		Patient patient = patientMapper.toPatientEntity(patientRequest);
		patient.setId(id);
		Patient savedPatient = patientRepository.save(patient);
		PatientResponse patientResponse = patientMapper.toPatientResponse(savedPatient);
		log.info("Returning patient response with ID : {}", patientResponse.getId());
		return patientResponse;
	}

	@Override
	public PatientResponse getPatientById(String patientId) {
		log.info("Fetching the patient details with ID : {}", patientId);
		Patient patient = patientRepository.findById(patientId)
				.orElseThrow(() -> new PatientNotFoundException("Patient not found with ID: " + patientId));
		PatientResponse patientResponse = patientMapper.toPatientResponse(patient);
		log.info("Returning patient response with ID : {}", patientResponse.getId());
		return patientResponse;
	}

	@Override
	public void deletePatientById(String patientId) {
		log.info("Fetching the patient details with ID : {}", patientId);
		Patient patient = patientRepository.findById(patientId)
				.orElseThrow(() -> new PatientNotFoundException("Patient not found with ID: " + patientId));
		log.info("Deleting the patient with ID : {}", patientId);
		patientRepository.delete(patient);
	}

	@Override
	public PatientResponse updatePatientById(String patientId, PatientRequest patientRequest) {
		log.info("Fetching the patient details with ID : {}", patientId);
		Patient patient = patientRepository.findById(patientId)
				.orElseThrow(() -> new PatientNotFoundException("Patient not found with ID: " + patientId));
		patientMapper.updatePatient(patientRequest, patient);
		Patient updatedPatient = patientRepository.save(patient);
		log.info("Patient details updated successfully in the database");
		PatientResponse patientResponse = patientMapper.toPatientResponse(updatedPatient);
		return patientResponse;
	}

	@Override
	public Boolean isPatientAvailable(String patientId) {
		Patient patient = patientRepository.findById(patientId)
				.orElseThrow(() -> new PatientNotFoundException("Invalid patient Id"));
		if (patient != null) {
			return true;
		}
		return false;
	}
}
