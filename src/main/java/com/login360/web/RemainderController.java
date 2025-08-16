package com.login360.web;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.login360.dto.RemainderDto;
import com.login360.model.Remainder;
import com.login360.services.RemainderService;
import com.login360.util.FrameResponseUtil;
import com.login360.util.ResponseMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/reminder")
public class RemainderController {

	@Autowired
	private final RemainderService remainderService;

	public RemainderController(RemainderService remainderService) {
		this.remainderService = remainderService;
	}

	@PostMapping("/save")
	public ResponseEntity<Map<String, Object>> saveRemainder(@RequestBody RemainderDto remainderDto) {
		log.debug("saveRemainder {}", remainderDto);
		try {
			final Remainder remainder = remainderService.saveOrUpdateRemainder(remainderDto);
			if (remainder != null) {
				return FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, HttpStatus.OK);
			} else {
				return FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			log.error("Error saving remainder: {}", e.getMessage(), e);
			return FrameResponseUtil.generateResponse(ResponseMessageUtil.INTERNAL_SERVER_ERROR,
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/update/{id}")
	public ResponseEntity<Map<String, Object>> updateRemainderStatus(@PathVariable long id, @RequestParam String status) {
		log.debug("updateRemainderStatus {} {}",id,status);
		try {
			final Remainder remainder = remainderService.updateStatus(id,status);
			if (remainder != null) {
				return FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, HttpStatus.OK);
			} else {
				return FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			log.error("Error saving remainder: {}", e.getMessage(), e);
			return FrameResponseUtil.generateResponse(ResponseMessageUtil.INTERNAL_SERVER_ERROR,
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@Async
	@GetMapping("/today")
	public ResponseEntity<List<RemainderDto>> getTodayRemainder() {
		log.info("getTodayRemainder");
		try {
			final List<RemainderDto> remainderList = remainderService.getAllRemainderByToday();
			return new ResponseEntity<>(remainderList, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error fetching today's remainder: {}", e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	
	@GetMapping("/user/{uid}")
	public ResponseEntity<List<RemainderDto>> getUserRemainders(@PathVariable String uid){
		log.info("getUserRemainders");
		try {
			final List<RemainderDto> remainderList = remainderService.getAllRemainderByTodayUser(uid);
			return new ResponseEntity<>(remainderList, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error fetching today's remainder: {}", e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/all")
	public ResponseEntity<List<RemainderDto>> getAllRemainder() {
		log.info("getAllRemainder");
		try {
			final List<RemainderDto> remainderList = remainderService.getAllRemainder();
			return new ResponseEntity<>(remainderList, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error fetching all remainders: {}", e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Map<String, Object>> deleteRemainder(@PathVariable long id) {
		log.debug("deleteRemainder {}", id);
		try {
			final boolean isDeleted = remainderService.deleteRemainder(id);
			if (isDeleted) {
				return FrameResponseUtil.generateResponse(ResponseMessageUtil.DELETED, HttpStatus.OK);
			} else {
				return FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			log.error("Error deleting remainder with ID {}: {}", id, e.getMessage(), e);
			return FrameResponseUtil.generateResponse(ResponseMessageUtil.INTERNAL_SERVER_ERROR,
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
