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

import com.login360.dto.CourseDto;
import com.login360.model.Courses;
import com.login360.services.CoursesService;
import com.login360.util.FrameResponseUtil;
import com.login360.util.ResponseMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/course")
public class CourseController {

	private final CoursesService coursesService;

	public CourseController(CoursesService coursesService) {
		this.coursesService = coursesService;
	}

	@PostMapping("/save")
	public ResponseEntity<Map<String, Object>> saveCourseType(@RequestBody CourseDto courseDto) {
		log.debug("saveCourseType - Received request: {}", courseDto.getName());
		if (courseDto == null || courseDto.getName() == null || courseDto.getName().isEmpty()) {
			return FrameResponseUtil.generateResponse("Invalid course details", HttpStatus.BAD_REQUEST);
		}
		final Courses courses = coursesService.saveOrUpdateCourses(courseDto);
		return courses != null ? FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, HttpStatus.OK)
				: FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
	}

	@GetMapping("/get/all")
	public ResponseEntity<List<CourseDto>> getAllCourseType() {
		log.info("Fetching all courses");
		return new ResponseEntity<>(coursesService.getAllCources(), HttpStatus.OK);
	}

	@GetMapping("/get/active")
	public ResponseEntity<List<CourseDto>> getActiveCourseType() {
		log.info("Fetching active courses");
		return new ResponseEntity<>(coursesService.getActiveCources(), HttpStatus.OK);
	}

}
