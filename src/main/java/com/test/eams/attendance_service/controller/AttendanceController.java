package com.test.eams.attendance_service.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.eams.attendance_service.dto.request.AttendanceRequest;
import com.test.eams.attendance_service.dto.response.AttendanceResponse;
import com.test.eams.attendance_service.dto.response.AttendanceSummaryResponse;
import com.test.eams.attendance_service.service.AttendanceService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/attendance")
@RequiredArgsConstructor
public class AttendanceController {
	
	
	private final AttendanceService attendanceService;
	
	@PostMapping("/markAttendance")
	public ResponseEntity<AttendanceResponse> markAttendance(
			@Valid @RequestBody AttendanceRequest attendanceRequest){
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(attendanceService.markAttendance(attendanceRequest));
	}
	
	@PostMapping("/checkout/{attendanceId}")
	public ResponseEntity<AttendanceResponse> updateCheckoutTime(
			@Valid @PathVariable Long attendanceId){
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(attendanceService.updateCheckoutTime(attendanceId));
	}
	
	@GetMapping("/employee/{employeeId}")
	public ResponseEntity<List<AttendanceResponse>> getAttendanceByEmployeeId(
			@PathVariable String employeeId){
		return ResponseEntity.status(HttpStatus.OK).body
				(attendanceService.getAttendanceByEmployeeId(employeeId));
	}
	
	@GetMapping("/date/{attendanceDate}")
	public ResponseEntity<List<AttendanceResponse>> getAttendanceByEmployeeId(
			@PathVariable LocalDate attendanceDate){
		return ResponseEntity.status(HttpStatus.OK).body
				(attendanceService.getAttendanceByDate(attendanceDate));
	}
	
	@GetMapping("/summary/employee/{employeeId}")
	public ResponseEntity<AttendanceSummaryResponse> getAttendanceSummary(
			@PathVariable String employeeId){
		return ResponseEntity.status(HttpStatus.OK).body(attendanceService.getAttendanceSummaryByEmployeeId(employeeId));
	}
	 
}
