package com.login360.web;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.login360.dto.SyllabusDto;
import com.login360.dto.SyllabusTopicsDto;
import com.login360.model.SyllabusTopics;
import com.login360.services.SyllabusService;
import com.login360.util.FrameResponseUtil;
import com.login360.util.ResponseMessageUtil;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/syllabus")
public class SyllabusController {

	private final SyllabusService syllabusService;

	public SyllabusController(SyllabusService syllabusService) {
		this.syllabusService = syllabusService;
	}

	@PostMapping("/save")
	public ResponseEntity<Map<String, Object>> saveSyllabus(@RequestBody @Valid SyllabusDto syllabusDto) {
		log.debug("saveSyllabus {}", syllabusDto);
		try {
			final boolean isSaved = syllabusService.saveSyllabus(syllabusDto);
			return isSaved ? FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, HttpStatus.CREATED)
					: FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			log.error("Error saving syllabus: {}", e.getMessage(), e);
			return FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PutMapping("/topic/update")
	public ResponseEntity<Map<String, Object>> updateSyllabusTopics(
			@RequestBody @Valid SyllabusTopicsDto syllabusTopicsDto) {
		log.debug("updateSyllabusTopics {}", syllabusTopicsDto);
		try {
			final SyllabusTopics sylTopics = syllabusService.updateSyllabusTopics(syllabusTopicsDto);
			return sylTopics != null ? FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, HttpStatus.OK)
					: FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			log.error("Error updating syllabus topics: {}", e.getMessage(), e);
			return FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PostMapping("/topic/save")
	public ResponseEntity<Map<String, Object>> saveSyllabusTopics(
			@RequestBody @Valid SyllabusTopicsDto syllabusTopicsDto) {
		log.debug("saveSyllabusTopics {}", syllabusTopicsDto);
		try {
			final SyllabusTopics sylTopics = syllabusService.updateSyllabusTopics(syllabusTopicsDto);
			return sylTopics != null
					? FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, HttpStatus.CREATED)
					: FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			log.error("Error saving syllabus topics: {}", e.getMessage(), e);
			return FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/getall")
	public ResponseEntity<List<SyllabusDto>> getAllSyllabus() {
		log.info("getAllSyllabus");
		try {
			final List<SyllabusDto> syllabusList = syllabusService.getAllSyllabus();
			return new ResponseEntity<>(syllabusList, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error fetching all syllabi: {}", e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/course")
	public ResponseEntity<List<SyllabusDto>> getSyllabusByCourse(@RequestParam("code") String courseCode) {
		log.info("getSyllabusByCourse for code: {}", courseCode);
		try {
			final List<SyllabusDto> syllabusList = syllabusService.getSyllabusByCourse(courseCode);
			return new ResponseEntity<>(syllabusList, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error fetching syllabus for course code {}: {}", courseCode, e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/get/topics")
	public ResponseEntity<List<SyllabusTopicsDto>> getAllTopics(@RequestParam("id") long syllabusId) {
		log.info("getAllTopics for syllabusId: {}", syllabusId);
		try {
			final List<SyllabusTopicsDto> topics = syllabusService.getAllTopicsBySyllabus(syllabusId);
			return new ResponseEntity<>(topics, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error fetching topics for syllabusId {}: {}", syllabusId, e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@DeleteMapping("/delete/topic")
	public ResponseEntity<Map<String, Object>> deleteSyllabusTopics(@RequestParam long id) {
		log.debug("deleteSyllabusTopics for id: {}", id);
		try {
			final boolean isDeleted = syllabusService.deleteTopic(id);
			return isDeleted ? FrameResponseUtil.generateResponse(ResponseMessageUtil.DELETED, HttpStatus.OK)
					: FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			log.error("Error deleting syllabus topic with id {}: {}", id, e.getMessage(), e);
			return FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@DeleteMapping("/delete/syllabus")
	public ResponseEntity<Map<String, Object>> deleteSyllabus(@RequestParam long id) {
		log.debug("deleteSyllabus for id: {}", id);
		try {
			final boolean isDeleted = syllabusService.deleteSyllabus(id);
			return isDeleted ? FrameResponseUtil.generateResponse(ResponseMessageUtil.DELETED, HttpStatus.OK)
					: FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			log.error("Error deleting syllabus with id {}: {}", id, e.getMessage(), e);
			return FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
