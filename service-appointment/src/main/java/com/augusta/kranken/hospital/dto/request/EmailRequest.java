package com.augusta.kranken.hospital.dto.request;

import java.util.Map;

import com.augusta.kranken.hospital.enums.EmailType;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EmailRequest {

	private String to;

	private EmailType emailType;

	private Map<String, Object> data;
}
