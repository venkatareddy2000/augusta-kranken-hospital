package com.augusta.kranken.hospital.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import com.augusta.kranken.hospital.dto.request.HospitalRequest;
import com.augusta.kranken.hospital.dto.request.HospitalResponse;
import com.augusta.kranken.hospital.model.Hospital;

@Mapper(componentModel = "spring")
public interface HospitalMapper {

	Hospital toHospitalEntity(HospitalRequest hospitalRequest);

	HospitalResponse toHospitalResponse(Hospital hospital);

	void updateHospital(HospitalRequest hospitalRequest, @MappingTarget Hospital hospital);

}
