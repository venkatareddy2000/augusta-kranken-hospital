package com.augusta.kranken.hospital.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.augusta.kranken.hospital.enums.LeaveStatus;
import com.augusta.kranken.hospital.enums.LeaveType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "staff_leave")
@Data
public class Leave {

	@Id
	@Column(nullable = false)
	private String leaveId;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "staff_id")
	private Staff staff;

	@Column(nullable = false)
	private LocalDate leaveStartDate;

	@Column(nullable = false)
	private LocalDate leaveEndDate;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private LeaveType leaveType;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private LeaveStatus status;

	@Column(nullable = false)
	private LocalDateTime createdAt;

	@Column(nullable = false)
	private LocalDateTime updatedAt;
}
