package com.augusta.kranken.hospital.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import com.augusta.kranken.hospital.dto.request.PatientRequest;
import com.augusta.kranken.hospital.dto.response.PatientResponse;
import com.augusta.kranken.hospital.model.Patient;

@Mapper(componentModel = "spring")
public interface PatientMapper {

	Patient toPatientEntity(PatientRequest patientRequest);

	PatientResponse toPatientResponse(Patient patient);

	void updatePatient(PatientRequest patientRequest, @MappingTarget Patient patient);
}
