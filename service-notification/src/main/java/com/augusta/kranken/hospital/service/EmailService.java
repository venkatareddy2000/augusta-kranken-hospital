package com.augusta.kranken.hospital.service;

import com.augusta.kranken.hospital.dto.request.EmailRequest;

public interface EmailService {

	void sendEmail(EmailRequest emailRequest);

}
