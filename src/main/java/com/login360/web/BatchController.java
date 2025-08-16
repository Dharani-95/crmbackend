package com.login360.web;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.login360.dto.BatchesDto;
import com.login360.dto.JwtTokenInfo;
import com.login360.model.Batches;
import com.login360.services.BatchesService;
import com.login360.util.ConstUtil;
import com.login360.util.FrameResponseUtil;
import com.login360.util.JwtServiceUtil;
import com.login360.util.ResponseMessageUtil;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/batch")
public class BatchController {

	private final BatchesService batchesService;
	private final JwtServiceUtil jwtServiceUtil;

	public BatchController(BatchesService batchesService, JwtServiceUtil jwtServiceUtil) {
		this.batchesService = batchesService;
		this.jwtServiceUtil = jwtServiceUtil;
	}

	@PostMapping("/save")
	public ResponseEntity<Map<String, Object>> saveBatch(@RequestBody BatchesDto batchesDto) {
		log.debug("saveBatch - Received request for batch: {}", batchesDto.getTitle()); // Log only necessary
		if (batchesDto == null || batchesDto.getTitle() == null || batchesDto.getTitle().isEmpty()) {
			return FrameResponseUtil.generateResponse("Invalid batch details", HttpStatus.BAD_REQUEST);
		}
		final Batches batches = batchesService.saveOrUpdateBatch(batchesDto);
		return batches != null ? FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, HttpStatus.OK)
				: FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
	}

	@GetMapping("/get/all")
	public ResponseEntity<List<BatchesDto>> getAllBatches() {
		log.info("Fetching all batches");
		return new ResponseEntity<>(batchesService.getAllBatchDetails(), HttpStatus.OK);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Map<String, Object>> deleteBatch(@PathVariable long id) {
		log.debug("deleteBatch - ID: {}", id);
		if (id <= 0) {
			return FrameResponseUtil.generateResponse("Invalid batch ID", HttpStatus.BAD_REQUEST);
		}
		final boolean isDeleted = batchesService.deleteBatch(id);
		return isDeleted ? FrameResponseUtil.generateResponse(ResponseMessageUtil.DELETED, HttpStatus.OK)
				: FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
	}

	@GetMapping("/status")
	public ResponseEntity<?> getBatchesByStatus(@RequestParam String status) {
		log.info("Fetching batches by status: {}", status);
		if (status == null || status.isEmpty()) {
			return FrameResponseUtil.generateResponse("Status is required", HttpStatus.BAD_REQUEST);
		}
		return new ResponseEntity<>(batchesService.getBatchesByStatus(status), HttpStatus.OK);
	}

	@GetMapping("/next/upcomming")
	public ResponseEntity<List<BatchesDto>> getNextUpcoming() {
		log.info("getNextUpcoming");
		return new ResponseEntity<>(batchesService.getNextUpcoming(), HttpStatus.OK);
	}
	
	@GetMapping("/current")
	public ResponseEntity<List<BatchesDto>> getCurrentBatch() {
		log.info("getCurrentBatch");
		return new ResponseEntity<>(batchesService.getCurrentMonth(), HttpStatus.OK);
	}

	@GetMapping("/course")
	public ResponseEntity<?> getBatchesByCourse(@RequestParam("code") String courseCode) {
		log.info("Fetching batches by course code: {}", courseCode);
		if (courseCode == null || courseCode.isEmpty()) {
			return FrameResponseUtil.generateResponse("Course code is required", HttpStatus.BAD_REQUEST);
		}
		return new ResponseEntity<>(batchesService.getBatchesByCourse(courseCode), HttpStatus.OK);
	}

	@GetMapping("/course/status")
	public ResponseEntity<?> getBatchesByStatusAndCourse(@RequestParam("code") String courseCode,
			@RequestParam String status) {
		log.info("Fetching batches by course and status");
		if (courseCode == null || courseCode.isEmpty() || status == null || status.isEmpty()) {
			return FrameResponseUtil.generateResponse("Course code and status are required", HttpStatus.BAD_REQUEST);
		}
		return new ResponseEntity<>(batchesService.getBatchesByStatusAndCourse(status, courseCode), HttpStatus.OK);
	}

	@GetMapping("/syllabus/topics")
	public ResponseEntity<?> getBatchesBySyllabusTopic(@RequestParam("id") long batchId) {
		log.info("Fetching syllabus topics for batch ID: {}", batchId);
		if (batchId <= 0) {
			return FrameResponseUtil.generateResponse("Invalid batch ID", HttpStatus.BAD_REQUEST);
		}
		return new ResponseEntity<>(batchesService.getBatchesBySyllabusTopic(batchId), HttpStatus.OK);
	}

	@GetMapping("/trainer")
	public ResponseEntity<List<BatchesDto>> getBatchesByTrainer(@RequestParam String uid,
			@RequestParam("code") String branchCode, @RequestParam String status, HttpServletRequest request) {
		log.info("Fetching batches for trainer with UID: {}", uid);
		final JwtTokenInfo jwtTokenInfo = jwtServiceUtil.getTokenInfo(request);
		if (jwtTokenInfo.getDeptCode().equalsIgnoreCase(ConstUtil.MNG_CODE)
				|| jwtTokenInfo.getDeptCode().equalsIgnoreCase(ConstUtil.ADMIN_CODE)) {
			return new ResponseEntity<>(batchesService.getAllBatchDetails(branchCode, status), HttpStatus.OK);
		}
		return new ResponseEntity<>(batchesService.getBatchesByUid(uid, branchCode, status), HttpStatus.OK);
	}
	
	
	
}
