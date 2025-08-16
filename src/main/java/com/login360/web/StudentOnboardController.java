package com.login360.web;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.login360.dto.StudentOnboardDto;
import com.login360.dto.StudentOnboardResponseDto;
import com.login360.services.StudentOnboardService;
import com.login360.util.FrameResponseUtil;
import com.login360.util.ResponseMessageUtil;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/student/onboard")
public class StudentOnboardController {

	private final StudentOnboardService onboardService;

	public StudentOnboardController(StudentOnboardService onboardService) {
		this.onboardService = onboardService;
	}

	@PostMapping("/save")
	public ResponseEntity<Map<String, Object>> onboardStudent(@RequestBody @Valid StudentOnboardDto studentOnboardDto) {
		log.debug("onboardStudent {}", studentOnboardDto.getBillNo());
		try {
			final boolean isOnboarded = onboardService.onboardStudent(studentOnboardDto);
			if (isOnboarded) {
				return FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, HttpStatus.OK);
			} else {
				return FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			log.error("Error onboarding student: {}", e.getMessage(), e);
			return FrameResponseUtil.generateResponse("Failed to onboard student", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/get/all")
	public ResponseEntity<List<StudentOnboardResponseDto>> getAllStudentBatches() {
		log.info("getAllStudentBatches");
		try {
			final List<StudentOnboardResponseDto> studentBatches = onboardService.getStudentOnboardResponse();
			return new ResponseEntity<>(studentBatches, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error fetching all student batches: {}", e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/get/batch")
	public ResponseEntity<List<StudentOnboardResponseDto>> getBatchInfoByStudent(@RequestParam String cid) {
		log.info("getBatchInfoByStudent cid: {}", cid);
		try {
			final List<StudentOnboardResponseDto> batchInfo = onboardService.getBatchByStudent(cid);
			if (batchInfo != null && !batchInfo.isEmpty()) {
				return new ResponseEntity<>(batchInfo, HttpStatus.OK);
			} else {
				return new ResponseEntity<>(Collections.emptyList(), HttpStatus.OK);
			}
		} catch (Exception e) {
			log.error("Error fetching batch info by student: {}", e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/get/student")
	public ResponseEntity<List<StudentOnboardResponseDto>> getStudentByBatch(@RequestParam("id") long batchId) {
		log.info("getStudentByBatch batchId: {}", batchId);
		try {
			final List<StudentOnboardResponseDto> students = onboardService.getStudentByBatch(batchId);
			if (students != null && !students.isEmpty()) {
				return new ResponseEntity<>(students, HttpStatus.OK);
			} else {
				return new ResponseEntity<>(HttpStatus.NOT_FOUND);
			}
		} catch (Exception e) {
			log.error("Error fetching students by batch: {}", e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@DeleteMapping("/delete/batch")
	public ResponseEntity<Map<String, Object>> deleteStudentOnboard(@RequestParam("id") long onboardId) {
		log.debug("deleteStudentOnboard onboardId: {}", onboardId);
		try {
			final boolean isDeleted = onboardService.deleteStudentOnboard(onboardId);
			return isDeleted ? FrameResponseUtil.generateResponse(ResponseMessageUtil.DELETED, HttpStatus.OK)
					: FrameResponseUtil.generateResponse("Failed to delete student onboarding", HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			log.error("Error deleting student onboard: {}", e.getMessage(), e);
			return FrameResponseUtil.generateResponse("Error occurred while deleting student onboarding",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}
