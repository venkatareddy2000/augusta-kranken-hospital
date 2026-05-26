package com.augusta.kranken.hospital.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import com.augusta.kranken.hospital.dto.request.AppointmentRequest;
import com.augusta.kranken.hospital.dto.response.AppointmentResponse;
import com.augusta.kranken.hospital.model.Appointment;

@Mapper(componentModel = "spring")
public interface AppointmentMapper {

	Appointment toAppointmentEntity(AppointmentRequest appointmentRequest);

	AppointmentResponse toAppointmentResponse(Appointment appointment);

	List<AppointmentResponse> toAppointmentResponse(List<Appointment> appointments);

	void updateAppointment(AppointmentRequest appointmentRequest, @MappingTarget Appointment appointment);

}
