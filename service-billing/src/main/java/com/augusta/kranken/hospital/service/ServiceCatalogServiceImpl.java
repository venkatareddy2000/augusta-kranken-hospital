package com.augusta.kranken.hospital.service;

import org.springframework.stereotype.Service;

import com.augusta.kranken.hospital.dao.ServiceCatalogRepository;
import com.augusta.kranken.hospital.dto.request.ServiceCatalogRequest;
import com.augusta.kranken.hospital.dto.request.ServiceCatalogResponse;
import com.augusta.kranken.hospital.enums.IdPrefix;
import com.augusta.kranken.hospital.enums.ServiceName;
import com.augusta.kranken.hospital.exception.custom.ServiceCatalogNotFoundException;
import com.augusta.kranken.hospital.mapper.ServiceCatalogMapper;
import com.augusta.kranken.hospital.model.ServiceCatalog;
import com.augusta.kranken.hospital.util.IdGenerator;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ServiceCatalogServiceImpl implements ServiceCatalogService {

	private ServiceCatalogRepository serviceCatalogRepository;

	private IdGenerator idGenerator;

	private ServiceCatalogMapper serviceCatalogMapper;

	public ServiceCatalogServiceImpl(ServiceCatalogRepository serviceCatalogRepository, IdGenerator idGenerator,
			ServiceCatalogMapper serviceCatalogMapper) {
		this.serviceCatalogRepository = serviceCatalogRepository;
		this.idGenerator = idGenerator;
		this.serviceCatalogMapper = serviceCatalogMapper;
	}

	@Override
	public ServiceCatalogResponse create(ServiceCatalogRequest serviceCatalogReqeust) {

		String serviceCatalogId = idGenerator.generateId(IdPrefix.SERVICE_CATALOG);

		ServiceCatalog serviceCatalog = serviceCatalogMapper.toServiceCatalogEntity(serviceCatalogReqeust);

		serviceCatalog.setId(serviceCatalogId);

		serviceCatalog.setCategory(serviceCatalogReqeust.getService().getCategory());

		ServiceCatalog savedServiceCatalog = serviceCatalogRepository.save(serviceCatalog);

		ServiceCatalogResponse serviceCatalogResponse = serviceCatalogMapper
				.toServiceCatalogResponse(savedServiceCatalog);

		return serviceCatalogResponse;
	}

	@Override
	public ServiceCatalogResponse getServiceCatalogById(String serviceCatalogId) {

		log.info("Fetching the service catalog details from database with Id : " + serviceCatalogId);

		ServiceCatalog serviceCatalog = serviceCatalogRepository.findById(serviceCatalogId).orElseThrow(
				() -> new ServiceCatalogNotFoundException("Invalid service catalog Id : " + serviceCatalogId));

		ServiceCatalogResponse serviceCatalogResponse = serviceCatalogMapper.toServiceCatalogResponse(serviceCatalog);

		serviceCatalogResponse.setCategory(serviceCatalog.getCategory());

		return serviceCatalogResponse;
	}

	@Override
	public void deleteServiceCatalogById(String serviceCatalogId) {

		log.info("Received the request to delete service catalog with Id : " + serviceCatalogId);

		serviceCatalogRepository.deleteById(serviceCatalogId);

		log.info("Successfully delete the service catalog");
	}

	@Override
	public ServiceCatalogResponse updateServiceCatalogById(String serviceCatalogId,
			ServiceCatalogRequest serviceCatalogRequest) {

		log.info("Received the request to update service catalog details with Id : " + serviceCatalogId);

		ServiceCatalog serviceCatalog = serviceCatalogRepository.findById(serviceCatalogId).orElseThrow(
				() -> new ServiceCatalogNotFoundException("Invalid service catalog Id : " + serviceCatalogId));

		serviceCatalogMapper.updateServiceCatalog(serviceCatalogRequest, serviceCatalog);

		serviceCatalog.setCategory(serviceCatalogRequest.getService().getCategory());

		ServiceCatalog savedServiceCatalog = serviceCatalogRepository.save(serviceCatalog);

		ServiceCatalogResponse serviceCatalogResponse = serviceCatalogMapper
				.toServiceCatalogResponse(savedServiceCatalog);

		serviceCatalogResponse.setCategory(savedServiceCatalog.getCategory());

		return serviceCatalogResponse;
	}

	@Override
	public ServiceCatalogResponse getServiceCatalogByServiceName(ServiceName serviceName) {

		ServiceCatalog serviceCatalog = serviceCatalogRepository.findByService(serviceName);

		ServiceCatalogResponse serviceCatalogResponse = serviceCatalogMapper.toServiceCatalogResponse(serviceCatalog);

		return serviceCatalogResponse;
	}
}
