package com.augusta.kranken.hospital.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.augusta.kranken.hospital.model.Hospital;

@Repository
public interface HospitalRepository extends JpaRepository<Hospital, String> {
	
	Optional<Hospital> findFirstBy();

}
 