package com.augusta.kranken.hospital.model;

import java.time.LocalDateTime;

import com.augusta.kranken.hospital.enums.Category;
import com.augusta.kranken.hospital.enums.ServiceName;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table
@Data
public class ServiceCatalog {

	@Id
	@Column(name = "service_catalog_id", nullable = false, unique = true)
	private String id;

	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private ServiceName service;

	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private Category category;

	@Column(nullable = false)
	private double rate;

	@Column(nullable = false)
	private LocalDateTime createdAt;

	@Column(nullable = false)
	private LocalDateTime updatedAt;

	@PrePersist
	public void prePersist() {
		this.createdAt = LocalDateTime.now();
		this.updatedAt = LocalDateTime.now();
	}

	@PreUpdate
	public void preUpdate() {
		this.updatedAt = LocalDateTime.now();
	}

}
