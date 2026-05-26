package com.augusta.kranken.hospital.util;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.augusta.kranken.hospital.enums.IdPrefix;

@Component
public class IdGenerator {

	public String generateId(IdPrefix idPrefix) {
		String id = UUID.randomUUID().toString().replace("-", "").substring(0, 7).toUpperCase();
		return idPrefix.getPrefix() + id;
	}

}
