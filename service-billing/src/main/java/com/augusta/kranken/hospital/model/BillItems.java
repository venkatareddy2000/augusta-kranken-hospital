package com.augusta.kranken.hospital.model;

import com.augusta.kranken.hospital.enums.Category;
import com.augusta.kranken.hospital.enums.ServiceName;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table
@Data
public class BillItems {
	@Id
	@Column(name = "bill_items_id", nullable = false, unique = true)
	private String id;

	@ManyToOne
	@JoinColumn(name = "bill_id")
	private Bill bill;

	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private ServiceName service;

	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private Category category;

	@Column(nullable = false)
	private int quantity;

	@Column(nullable = false)
	private double rate;

	@Column(nullable = false)
	private double amount;
}
