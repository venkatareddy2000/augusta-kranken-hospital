package com.augusta.kranken.hospital.service;

import org.springframework.stereotype.Service;

import com.augusta.kranken.hospital.client.PatientClient;
import com.augusta.kranken.hospital.dto.response.PatientResponse;
import com.augusta.kranken.hospital.util.CacheKeys;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class PatientCacheServiceImpl implements PatientCacheService {

	private static final long TTL = 3600;

	private PatientClient patientClient;

	private CacheService cacheService;

	public PatientCacheServiceImpl(PatientClient patientClient, CacheService cacheService) {
		this.patientClient = patientClient;
		this.cacheService = cacheService;
	}

	@Override
	public PatientResponse getPatient(String patientId) {
		String key = CacheKeys.patient(patientId);
		PatientResponse patientResponse = cacheService.get(key, PatientResponse.class);
		if (patientResponse != null) {
			log.info("Cache HIT");
			return patientResponse;
		}
		log.info("Cache Missing, calling patient service");
		PatientResponse patient = patientClient.getPatientById(patientId).getBody();
		cacheService.set(key, patient, TTL);
		return patient;
	}
}
