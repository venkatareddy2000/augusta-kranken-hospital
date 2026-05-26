package com.augusta.kranken.hospital.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.augusta.kranken.hospital.model.Leave;

@Repository
public interface LeaveRepository extends JpaRepository<Leave, String> {

	Leave findByStaffId(String staffId);

}
