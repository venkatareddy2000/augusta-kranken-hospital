package com.augusta.kranken.hospital.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.augusta.kranken.hospital.dto.request.ServiceCatalogRequest;
import com.augusta.kranken.hospital.dto.request.ServiceCatalogResponse;
import com.augusta.kranken.hospital.enums.ServiceName;
import com.augusta.kranken.hospital.service.ServiceCatalogService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/service-catalog")
@Slf4j
public class ServiceCatalogController {

	private ServiceCatalogService serviceCatalogService;

	public ServiceCatalogController(ServiceCatalogService serviceCatalogService) {
		this.serviceCatalogService = serviceCatalogService;
	}

	@PostMapping
	public ResponseEntity<ServiceCatalogResponse> createServiceCatalog(
			@RequestBody ServiceCatalogRequest serviceCatalogReqeust) {
		log.info("Received the request to create service catalog entry");
		ServiceCatalogResponse serviceCatalogResponse = serviceCatalogService.create(serviceCatalogReqeust);
		log.info("Created service catalog entry with Id : " + serviceCatalogResponse.getId());
		return ResponseEntity.status(HttpStatus.CREATED).body(serviceCatalogResponse);
	}

	@GetMapping("/serviceCatalogId/{serviceCatalogId}")
	public ResponseEntity<ServiceCatalogResponse> getServiceCatalog(@PathVariable String serviceCatalogId) {
		log.info("Received the request to get the service catalog details with Id : " + serviceCatalogId);
		ServiceCatalogResponse serviceCatalogResponse = serviceCatalogService.getServiceCatalogById(serviceCatalogId);
		log.info("Returning the service catalog response");
		return ResponseEntity.status(HttpStatus.OK).body(serviceCatalogResponse);
	}

	@GetMapping("/serviceName/{serviceName}")
	public ResponseEntity<ServiceCatalogResponse> getServiceCatalogByServiceName(@PathVariable ServiceName serviceName) {
		log.info("Received the request to get the service catalog details with name : " + serviceName);
		ServiceCatalogResponse serviceCatalogResponse = serviceCatalogService.getServiceCatalogByServiceName(serviceName);
		log.info("Returning the service catalog response");
		return ResponseEntity.status(HttpStatus.OK).body(serviceCatalogResponse);
	}

	@PutMapping("/serviceCatalogId/{serviceCatalogId}")
	public ResponseEntity<ServiceCatalogResponse> updateServiceCatalog(@PathVariable String serviceCatalogId,
			@RequestBody ServiceCatalogRequest serviceCatalogReqeust) {
		log.info("Received the request to update service catalog with Id : " + serviceCatalogId);
		ServiceCatalogResponse serviceCatalogResponse = serviceCatalogService.updateServiceCatalogById(serviceCatalogId,
				serviceCatalogReqeust);
		log.info("Updated service catalog with Id : " + serviceCatalogResponse.getId());
		return ResponseEntity.status(HttpStatus.CREATED).body(serviceCatalogResponse);
	}

	@DeleteMapping("/serviceCatalogId/{serviceCatalogId}")
	public ResponseEntity<String> deleteServiceCatalog(@PathVariable String serviceCatalogId) {
		log.info("Received the request to delete the service catalog details with Id : " + serviceCatalogId);
		serviceCatalogService.deleteServiceCatalogById(serviceCatalogId);
		log.info("Returning the service catalog response");
		return ResponseEntity.status(HttpStatus.OK).body("Service catalog deleted successfully!!");
	}

}
