package com.augusta.kranken.hospital;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ServiceStaffApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServiceStaffApplication.class, args);
	}

}
