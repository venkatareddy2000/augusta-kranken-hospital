package com.augusta.kranken.hospital.model;

import java.time.LocalDateTime;
import java.time.LocalTime;

import org.hibernate.annotations.CreationTimestamp;

import com.augusta.kranken.hospital.enums.ShiftName;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "shift")
@Data
public class Shift {

	@Id
	@Column(nullable = false)
	private String shiftId;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private ShiftName shiftName;

	@Column(nullable = false)
	private LocalTime startTime;

	@Column(nullable = false)
	private LocalTime endTime;

	@CreationTimestamp
	@Column(nullable = false)
	private LocalDateTime createdAt;
}
