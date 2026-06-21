package com.test.eams.attendance_service.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.test.eams.attendance_service.entity.Attendance;

public interface AttendanceRepository extends JpaRepository<Attendance, Long>{

	boolean existsByEmployeeIdAndAttendanceDate(String employeeId, LocalDate attendanceDate);
	Optional<List<Attendance>> findByEmployeeId(String employeeId);
	Optional<List<Attendance>> findByAttendanceDate(LocalDate attendanceDate);
}
