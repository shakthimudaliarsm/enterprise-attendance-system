package com.test.eams.attendance_service.dto.response;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class AttendanceSummaryResponse {
	private long totalDays;
	private long presentDays;
}
