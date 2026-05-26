package com.augusta.kranken.hospital.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.augusta.kranken.hospital.enums.Gender;
import com.augusta.kranken.hospital.enums.PaymentMode;
import com.augusta.kranken.hospital.enums.PaymentStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table
@Data

public class Bill {
	@Id
	@Column(name = "bill_id", nullable = false, unique = true)
	private String id;

	@Column(nullable = false)
	private String invoiceNumber;

	@Column(nullable = false)
	private String patientId;

	@Column(nullable = false)
	private String patientName;

	@Column(nullable = false)
	private long patientPhoneNumber;

	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private Gender gender;

	@Column(nullable = false)
	private String address;

	@Column(nullable = false)
	private LocalDate billDate;

	@Enumerated(EnumType.STRING)
	private PaymentMode paymentMode;

	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private PaymentStatus paymentStatus;

	@OneToMany(mappedBy = "bill", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	private List<BillItems> billItems;

	@Column(nullable = false)
	private double total;

	private double tax;

	private double discount;

	@Column(nullable = false)
	private double subtotal;

	@Column(nullable = false)
	private String amountInWords;

	private String pdfObjectKey;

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
