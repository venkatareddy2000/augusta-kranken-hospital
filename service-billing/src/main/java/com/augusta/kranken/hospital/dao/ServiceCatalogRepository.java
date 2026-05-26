package com.augusta.kranken.hospital.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.augusta.kranken.hospital.enums.ServiceName;
import com.augusta.kranken.hospital.model.ServiceCatalog;

@Repository
public interface ServiceCatalogRepository extends JpaRepository<ServiceCatalog, String> {

	ServiceCatalog findByService(ServiceName serviceName);

}
