package com.augusta.kranken.hospital.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import com.augusta.kranken.hospital.dto.request.BillRequest;
import com.augusta.kranken.hospital.dto.request.PaymentUpdateRequest;
import com.augusta.kranken.hospital.dto.response.BillResponse;
import com.augusta.kranken.hospital.model.Bill;

@Mapper(componentModel = "spring")
public interface BillMapper {

	Bill toBillEntity(BillRequest billRequest);

	BillResponse toBillResponse(Bill bill);

	void updateBillEntity(PaymentUpdateRequest paymentUpdateRequest, @MappingTarget Bill bill);

}
