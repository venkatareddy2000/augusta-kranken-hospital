package com.augusta.kranken.hospital.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.augusta.kranken.hospital.model.Bill;

@Repository
public interface BillRepository extends JpaRepository<Bill, String> {

}
