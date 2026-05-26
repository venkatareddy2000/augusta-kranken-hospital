package com.augusta.kranken.hospital;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ServiceAppointmentApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServiceAppointmentApplication.class, args);
	}

}
