package com.login360.services;

import java.io.ByteArrayOutputStream;
import java.util.List;

import com.login360.dto.StudentAttRepotDto;
import com.login360.dto.StudentSearchDto;

import jakarta.servlet.http.HttpServletResponse;

public interface StudentReportService {

	List<StudentAttRepotDto> searchStudentAttendanceDetails(StudentSearchDto studentSearchDto);
	
	ByteArrayOutputStream downloadStudentReport(StudentSearchDto studentSearchDto, HttpServletResponse response);
	
}
