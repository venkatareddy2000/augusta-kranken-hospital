package com.augusta.kranken.hospital.dto.request;

import com.augusta.kranken.hospital.enums.EmailType;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BrevoEmailRequest {

	private String to;

	private EmailType emailType;

	private String body;

}
