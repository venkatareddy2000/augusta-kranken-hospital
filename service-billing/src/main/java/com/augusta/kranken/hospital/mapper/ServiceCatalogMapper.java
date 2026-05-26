package com.augusta.kranken.hospital.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import com.augusta.kranken.hospital.dto.request.ServiceCatalogRequest;
import com.augusta.kranken.hospital.dto.request.ServiceCatalogResponse;
import com.augusta.kranken.hospital.model.ServiceCatalog;

@Mapper(componentModel = "spring")
public interface ServiceCatalogMapper {

	ServiceCatalog toServiceCatalogEntity(ServiceCatalogRequest serviceCatalogRequest);

	ServiceCatalogResponse toServiceCatalogResponse(ServiceCatalog serviceCatalog);

	void updateServiceCatalog(ServiceCatalogRequest serviceCatalogRequest,
			@MappingTarget ServiceCatalog serviceCatalog);

}
