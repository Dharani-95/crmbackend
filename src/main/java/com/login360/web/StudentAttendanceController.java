package com.login360.web;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.login360.dto.StudentAttendanceInfoDto;
import com.login360.exception.RecordNotFoundException;
import com.login360.services.StudentAttendanceInfoService;
import com.login360.util.FrameResponseUtil;
import com.login360.util.ResponseMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/student/attendance")
public class StudentAttendanceController {

	private final StudentAttendanceInfoService stuAttendanceInfoService;

	public StudentAttendanceController(StudentAttendanceInfoService stuAttendanceInfoService) {
		this.stuAttendanceInfoService = stuAttendanceInfoService;
	}

	@PostMapping("/save")
	public ResponseEntity<Map<String, Object>> saveStudentAttendance(
			@RequestBody StudentAttendanceInfoDto studentAttendanceInfoDto) {
		log.debug("saveStudentAttendance {}", studentAttendanceInfoDto);
		try {
			final boolean isOnboarded = stuAttendanceInfoService.saveStudentAttendance(studentAttendanceInfoDto);
			if (isOnboarded) {
				return FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, HttpStatus.OK);
			} else {
				return FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			log.error("Error saving student attendance: {}", e.getMessage(), e);
			return FrameResponseUtil.generateResponse(ResponseMessageUtil.INTERNAL_SERVER_ERROR,
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/get/batch")
	public ResponseEntity<?> getStudentAttendance(@RequestParam long batchId, @RequestParam String attDate) {
		log.info("getStudentAttendance batchId: {}, attDate: {}", batchId, attDate);
		try {
			final StudentAttendanceInfoDto attendanceInfo = stuAttendanceInfoService.getAttendanceInfo(batchId,
					attDate);
			if (attendanceInfo != null) {
				return new ResponseEntity<>(attendanceInfo, HttpStatus.OK);
			} else {
				throw new RecordNotFoundException("Information not found");
			}
		} catch (Exception e) {
			if (e instanceof RecordNotFoundException) {
				log.warn("Error fetching student attendance Not Found: {}", e.getMessage(), e);
				throw new RecordNotFoundException(e.getMessage());
			}
			log.error("Error fetching student attendance: {}", e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/batch/report")
	public ResponseEntity<List<StudentAttendanceInfoDto>> getBatchAttendanceReport(@RequestParam long batchId) {
		log.info("getBatchAttendanceReport batchId: {}", batchId);
		try {
			final List<StudentAttendanceInfoDto> report = stuAttendanceInfoService.getBatchAttendanceReport(batchId);
			if (report != null && !report.isEmpty()) {
				return new ResponseEntity<>(report, HttpStatus.OK);
			} else {
				return new ResponseEntity<>(HttpStatus.NOT_FOUND);
			}
		} catch (Exception e) {
			log.error("Error fetching batch attendance report: {}", e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/report")
	public ResponseEntity<Map<String, Object>> getStudentAttendanceReport(@RequestParam long batchId) {
		log.info("getStudentAttendanceReport batchId: {}", batchId);
		try {
			final Map<String, Object> report = stuAttendanceInfoService.getStudentAttendanceReport(batchId);
			if (report != null && !report.isEmpty()) {
				return new ResponseEntity<>(report, HttpStatus.OK);
			} else {
				return new ResponseEntity<>(HttpStatus.NOT_FOUND);
			}
		} catch (Exception e) {
			log.error("Error fetching student attendance report: {}", e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/batch/overall/report")
	public ResponseEntity<Map<String, Object>> getBatchAttendanceOverallReport(@RequestParam long batchId) {
		log.info("getBatchAttendanceOverallReport batchId: {}", batchId);
		try {
			final Map<String, Object> report = stuAttendanceInfoService.getBatchAttendanceOverallReport(batchId);
			if (report != null && !report.isEmpty()) {
				return new ResponseEntity<>(report, HttpStatus.OK);
			} else {
				return new ResponseEntity<>(HttpStatus.NOT_FOUND);
			}
		} catch (Exception e) {
			log.error("Error fetching batch overall attendance report: {}", e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}