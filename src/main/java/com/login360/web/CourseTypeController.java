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

import com.login360.dto.CoursesTypeDto;
import com.login360.model.CoursesType;
import com.login360.services.CoursesTypeService;
import com.login360.util.FrameResponseUtil;
import com.login360.util.ResponseMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/course/type")
public class CourseTypeController {

	private final CoursesTypeService coursesTypeService;

    public CourseTypeController(CoursesTypeService coursesTypeService) {
        this.coursesTypeService = coursesTypeService;
    }

	@PostMapping("/save")
    public ResponseEntity<Map<String, Object>> saveCourseType(@RequestBody CoursesTypeDto coursesTypeDto) {
        log.debug("saveCourseType - Received request: {}", coursesTypeDto.getName());
        if (coursesTypeDto == null || coursesTypeDto.getName() == null || coursesTypeDto.getName().isEmpty()) {
            return FrameResponseUtil.generateResponse("Invalid course type details", HttpStatus.BAD_REQUEST);
        }
        final CoursesType coursesType = coursesTypeService.saveOrUpdateCourcesType(coursesTypeDto);
        return coursesType != null
                ? FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, HttpStatus.OK)
                : FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
    }

    @GetMapping("/get/all")
    public ResponseEntity<List<CoursesTypeDto>> getAllCourseType() {
        log.info("Fetching all course types");
        final List<CoursesTypeDto> courseTypes = coursesTypeService.getAllCoursesType();
        return new ResponseEntity<>(courseTypes, HttpStatus.OK);
    }

    @GetMapping("/get/active")
    public ResponseEntity<List<CoursesTypeDto>> getActiveCourseType() {
        log.info("Fetching active course types");
        final List<CoursesTypeDto> activeCourseTypes = coursesTypeService.getActiveCoursesType();
        return new ResponseEntity<>(activeCourseTypes, HttpStatus.OK);
    }

}
