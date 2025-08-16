package com.login360.web;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.login360.dto.StatusDto;
import com.login360.model.Status;
import com.login360.services.StatusService;
import com.login360.util.FrameResponseUtil;
import com.login360.util.ResponseMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/status")
public class StatusController {

	private final StatusService statusService;

	public StatusController(StatusService statusService) {
		this.statusService = statusService;
	}

	@PostMapping("/save")
	public ResponseEntity<Map<String, Object>> saveStatus(@RequestBody StatusDto statusDto) {
		log.debug("saveStatus {}", statusDto);
		try {
			final Status status = statusService.saveOrUpdateStatus(statusDto);
			if (status != null) {
				return FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, HttpStatus.OK);
			} else {
				return FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			log.error("Error saving status: {}", e.getMessage(), e);
			return FrameResponseUtil.generateResponse(ResponseMessageUtil.INTERNAL_SERVER_ERROR,
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/get/all")
	public ResponseEntity<List<StatusDto>> getAllStatus() {
		log.info("Fetching all statuses");
		try {
			final List<StatusDto> statuses = statusService.getAllStatus();
			return new ResponseEntity<>(statuses, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error fetching all statuses: {}", e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/get/series")
	public ResponseEntity<List<StatusDto>> getAllBySeries() {
		log.info("Fetching statuses by series/order");
		try {
			final List<StatusDto> statuses = statusService.getAllByActiveAndOrder();
			return new ResponseEntity<>(statuses, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error fetching statuses by series: {}", e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/get/active")
	public ResponseEntity<List<StatusDto>> getActiveStatus() {
		log.info("Fetching active statuses");
		try {
			final List<StatusDto> activeStatuses = statusService.getActiveStatus();
			return new ResponseEntity<>(activeStatuses, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error fetching active statuses: {}", e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
