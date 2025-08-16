package com.login360.web;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.login360.dto.StudentAttRepotDto;
import com.login360.dto.StudentSearchDto;
import com.login360.services.StudentReportService;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/student/report")
public class StudentReportController {

	private final StudentReportService studentReportService;

	public StudentReportController(StudentReportService studentReportService) {
		this.studentReportService = studentReportService;
	}

	@PostMapping("/search")
	public ResponseEntity<List<StudentAttRepotDto>> searchStudentReport(
			@RequestBody StudentSearchDto studentSearchDto) {
		log.info("searchStudentReport for studentSearchDto: {}", studentSearchDto);

		try {
			final List<StudentAttRepotDto> reportData = studentReportService
					.searchStudentAttendanceDetails(studentSearchDto);
			if (reportData.isEmpty()) {
				return new ResponseEntity<>(HttpStatus.NO_CONTENT);
			}
			return new ResponseEntity<>(reportData, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error during searching student report: {}", e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PostMapping("/download")
	public ResponseEntity<InputStreamResource> downloadStudentReport(
			@RequestBody @Valid StudentSearchDto studentSearchDto, HttpServletResponse response) {
		log.info("downloadStudentReport for studentSearchDto: {}", studentSearchDto);
		try {
			final ByteArrayOutputStream out = studentReportService.downloadStudentReport(studentSearchDto, response);
			final HttpHeaders headers = new HttpHeaders();
			headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=student_report.xlsx");
			headers.add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_OCTET_STREAM_VALUE);

			return ResponseEntity.ok().headers(headers)
					.body(new InputStreamResource(new ByteArrayInputStream(out.toByteArray())));
		} catch (Exception e) {
			log.error("Error during downloading student report: {}", e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
