package com.test.eams.attendance_service.dto.request;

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
public class AttendanceRequest {
	@NotNull(message = "Employee Id is mandatory")
	private String employeeId;
	@NotNull(message = "Attendance date is mandatory")
	private LocalDate attendanceDate;
	@NotNull(message = "Attendance Check In Time is mandatory")
	private LocalTime checkInTime;
	
}


