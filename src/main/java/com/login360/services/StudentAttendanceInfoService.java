package com.login360.services;

import java.util.List;
import java.util.Map;

import com.login360.dto.StudentAttendanceInfoDto;


public interface StudentAttendanceInfoService {

	boolean saveStudentAttendance(StudentAttendanceInfoDto studentAttendanceInfoDto);

	StudentAttendanceInfoDto getAttendanceInfo(long batchId, String attDate);

	List<StudentAttendanceInfoDto> getBatchAttendanceReport(long batchId);

	Map<String, Object> getBatchAttendanceOverallReport(long batchId);

	Map<String, Object> getStudentAttendanceReport(long batchId);

}
