package com.test.eams.attendance_service.dto.response;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;

import com.test.eams.attendance_service.entity.STATUS;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AttendanceResponse {
	private Long id;
	private String employeeId;
	private LocalDate attendanceDate;
	private LocalTime checkInTime;
	private LocalTime checkOutTime;
	private STATUS status;
	private Duration duration;
}


