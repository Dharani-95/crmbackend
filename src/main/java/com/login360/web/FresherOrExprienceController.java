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

import com.login360.dto.FresherOrExprienceDto;
import com.login360.model.FresherOrExprience;
import com.login360.services.FresherOrExprienceService;
import com.login360.util.FrameResponseUtil;
import com.login360.util.ResponseMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/fresh/expr")
public class FresherOrExprienceController {

	private final FresherOrExprienceService fresherOrExprienceService;

	public FresherOrExprienceController(FresherOrExprienceService fresherOrExprienceService) {
		this.fresherOrExprienceService = fresherOrExprienceService;
	}

	@PostMapping("/save")
	public ResponseEntity<Map<String, Object>> saveFresherOrExprience(
			@RequestBody FresherOrExprienceDto fresherOrExprienceDto) {
		log.debug("saveFresherOrExprience {}", fresherOrExprienceDto.toString());
		try {
			final FresherOrExprience fresherOrExprience = fresherOrExprienceService
					.saveOrUpdateFresherOrExprience(fresherOrExprienceDto);
			if (fresherOrExprience != null) {
				log.info("Successfully saved fresher or experience: {}", fresherOrExprienceDto);
				return FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, HttpStatus.CREATED);
			} else {
				log.error("Failed to save fresher or experience: {}", fresherOrExprienceDto);
				return FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			log.error("Error occurred while saving fresher or experience: {}", e.getMessage());
			return FrameResponseUtil.generateResponse("An error occurred while saving the fresher or experience",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/get/all")
	public ResponseEntity<List<FresherOrExprienceDto>> getAllFresherOrExprience() {
		log.info("Fetching all fresher or experience records");
		try {
			final List<FresherOrExprienceDto> fresherOrExprienceList = fresherOrExprienceService
					.getAllFresherOrExprience();
			return new ResponseEntity<>(fresherOrExprienceList, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error occurred while fetching all fresher or experience records: {}", e.getMessage());
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/get/active")
	public ResponseEntity<List<FresherOrExprienceDto>> getActiveFresherOrExprience() {
		log.info("Fetching active fresher or experience records");
		try {
			final List<FresherOrExprienceDto> activeFresherOrExprienceList = fresherOrExprienceService
					.getActiveFresherOrExprience();
			return new ResponseEntity<>(activeFresherOrExprienceList, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error occurred while fetching active fresher or experience records: {}", e.getMessage());
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}
