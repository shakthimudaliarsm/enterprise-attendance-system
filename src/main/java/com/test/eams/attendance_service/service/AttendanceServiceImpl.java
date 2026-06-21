package com.test.eams.attendance_service.service;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.eams.attendance_service.dto.request.AttendanceRequest;
import com.test.eams.attendance_service.dto.response.AttendanceResponse;
import com.test.eams.attendance_service.dto.response.AttendanceSummaryResponse;
import com.test.eams.attendance_service.entity.Attendance;
import com.test.eams.attendance_service.entity.STATUS;
import com.test.eams.attendance_service.exception.AttendanceAlreadyCheckedoutException;
import com.test.eams.attendance_service.exception.AttendanceAlreadyMarkedException;
import com.test.eams.attendance_service.exception.AttendanceNotFoundException;
import com.test.eams.attendance_service.repository.AttendanceRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AttendanceServiceImpl implements AttendanceService{
	
	
	private final AttendanceRepository attendanceRepository;
	
	public AttendanceResponse markAttendance(AttendanceRequest request) {
		String employeeId = request.getEmployeeId();
		LocalDate attendanceDate = request.getAttendanceDate();
		boolean alreadyMarked = attendanceRepository.existsByEmployeeIdAndAttendanceDate(employeeId,
				attendanceDate);
		
		if(alreadyMarked) {
			throw new AttendanceAlreadyMarkedException("Attendance already marked for the day");
		}
		
		Attendance attendance = Attendance.builder()
				.employeeId(employeeId)
				.attendanceDate(attendanceDate)
				.checkInTime(request.getCheckInTime())
				.status(STATUS.PRESENT)
				.build();
		
		Attendance savedAttendance = attendanceRepository.save(attendance);
		
		return mapToAttendance(savedAttendance);
	}

	@Override
	public AttendanceResponse updateCheckoutTime(Long attendanceId) {
		
		Attendance attendance = attendanceRepository.findById(attendanceId)
				.orElseThrow(()-> new AttendanceNotFoundException("Attendance not found"));
				
		if(attendance.getCheckOutTime()!=null)
			throw new AttendanceAlreadyCheckedoutException("Attendance already checkedout");
		
		attendance.setCheckOutTime(LocalTime.now());
		Duration duration = Duration.between(attendance.getCheckInTime(), LocalTime.now());
		attendance.setDuration(duration);
		long hours = duration.toHours();
		if(hours <= 4)
			attendance.setStatus(STATUS.HALF_DAY);		
		Attendance savedAttendance = attendanceRepository.save(attendance);
		return mapToAttendance(savedAttendance);
	} 
	
	

	@Override
	public List<AttendanceResponse> getAttendanceByEmployeeId(String employeeId) {
		List<Attendance> attendanceList = attendanceRepository.findByEmployeeId(employeeId)
				.orElseThrow(()-> new AttendanceNotFoundException("Attendance not found for employeeId : "+employeeId));
		
		return attendanceList.stream().map(att->mapToAttendance(att)).collect(Collectors.toList());
		
	}

	@Override
	public List<AttendanceResponse> getAttendanceByDate(LocalDate attendanceDate) {
		List<Attendance> attendanceList = attendanceRepository.findByAttendanceDate(attendanceDate)
				.orElseThrow(()-> new AttendanceNotFoundException("Attendance not found for date : "+attendanceDate));
		
		return attendanceList.stream().map(att->mapToAttendance(att)).collect(Collectors.toList());
		
	}
	
	private AttendanceResponse mapToAttendance(Attendance savedAttendance) {
		return AttendanceResponse.builder()
				.employeeId(savedAttendance.getEmployeeId())
				.attendanceDate(savedAttendance.getAttendanceDate())
				.checkInTime(savedAttendance.getCheckInTime())
				.checkOutTime(savedAttendance.getCheckOutTime())
				.id(savedAttendance.getId())
				.status(savedAttendance.getStatus())
				.duration(savedAttendance.getDuration())
				.build();
	}

	@Override
	public AttendanceSummaryResponse getAttendanceSummaryByEmployeeId(String employeeId) {
		List<Attendance> attendanceList = 
				attendanceRepository.findByEmployeeId(employeeId)
				.orElseThrow(() ->new AttendanceNotFoundException("Attendance not found"));
		
		int totalDays = attendanceList.size();
		long presentDays = attendanceList.stream()
				.filter(attd -> attd.getStatus().equals(STATUS.PRESENT)).count();
		long halfDays = (long) (attendanceList.stream().filter(attd->attd.getStatus()
				.equals(STATUS.HALF_DAY)).count()*0.5);
		presentDays = presentDays+halfDays;
		
		
		return AttendanceSummaryResponse.builder()
		.totalDays(totalDays).presentDays(presentDays).build();
	}
}
