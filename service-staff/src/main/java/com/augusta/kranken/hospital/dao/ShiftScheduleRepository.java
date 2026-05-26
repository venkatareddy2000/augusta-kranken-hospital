package com.augusta.kranken.hospital.dao;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.augusta.kranken.hospital.model.ShiftSchedule;

@Repository
public interface ShiftScheduleRepository extends JpaRepository<ShiftSchedule, String> {
	Optional<ShiftSchedule> findByStaff_IdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(String staffId,
			LocalDate start, LocalDate end);
}
