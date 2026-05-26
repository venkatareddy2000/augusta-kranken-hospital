package com.augusta.kranken.hospital.service;

import java.util.Map;

import com.augusta.kranken.hospital.enums.EmailType;

public interface EmailTemplateService {

	String getTemplate(EmailType emailType, Map<String, Object> data);

}
