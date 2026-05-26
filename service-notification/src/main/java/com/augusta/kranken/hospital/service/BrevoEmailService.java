package com.augusta.kranken.hospital.service;

import com.augusta.kranken.hospital.dto.request.BrevoEmailRequest;

public interface BrevoEmailService {

	void sendEmail(BrevoEmailRequest brevoEmailRequest);
}
