package com.augusta.kranken.hospital.service;

import com.augusta.kranken.hospital.dto.request.ServiceCatalogRequest;
import com.augusta.kranken.hospital.dto.request.ServiceCatalogResponse;
import com.augusta.kranken.hospital.enums.ServiceName;

public interface ServiceCatalogService {

	ServiceCatalogResponse create(ServiceCatalogRequest serviceCatalogReqeust);

	ServiceCatalogResponse getServiceCatalogById(String serviceCatalogId);

	void deleteServiceCatalogById(String serviceCatalogId);

	ServiceCatalogResponse updateServiceCatalogById(String serviceCatalogId,
			ServiceCatalogRequest serviceCatalogReqeust);

	ServiceCatalogResponse getServiceCatalogByServiceName(ServiceName serviceName);
}
