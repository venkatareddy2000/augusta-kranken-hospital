package com.augusta.kranken.hospital.dao;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.augusta.kranken.hospital.model.ShiftOverride;

@Repository
public interface ShiftOverrideRepository extends JpaRepository<ShiftOverride, String> {

	Optional<ShiftOverride> findByStaff_IdAndDate(String staffId, LocalDate date);

}
