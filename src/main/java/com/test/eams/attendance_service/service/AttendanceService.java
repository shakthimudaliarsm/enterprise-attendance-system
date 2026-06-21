package com.test.eams.attendance_service.service;

import java.time.LocalDate;
import java.util.List;

import com.test.eams.attendance_service.dto.request.AttendanceRequest;
import com.test.eams.attendance_service.dto.response.AttendanceResponse;
import com.test.eams.attendance_service.dto.response.AttendanceSummaryResponse;

public interface AttendanceService{
	AttendanceResponse markAttendance(AttendanceRequest request);
	AttendanceResponse updateCheckoutTime(Long attendanceId);
	List<AttendanceResponse> getAttendanceByEmployeeId(String employeeId);
	List<AttendanceResponse> getAttendanceByDate(LocalDate attendanceDate);
	AttendanceSummaryResponse getAttendanceSummaryByEmployeeId(String employeeId);
}
