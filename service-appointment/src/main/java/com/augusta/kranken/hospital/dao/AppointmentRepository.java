package com.augusta.kranken.hospital.dao;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.augusta.kranken.hospital.model.Appointment;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, String> {

	boolean existsByStaffIdAndAppointmentDateAndAppointmentStartTime(String staffId, LocalDate appointmentDate,
			LocalTime appointmentStartTime);

	List<Appointment> findByStaffIdAndAppointmentDate(String staffId, LocalDate date);

}
