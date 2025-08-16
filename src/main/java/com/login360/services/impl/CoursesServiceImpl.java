package com.login360.services.impl;

import java.util.Collections;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 

import com.login360.dao.CoursesRepositoryImpl;
import com.login360.dto.CourseDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.exception.RecordNotFoundException;
import com.login360.model.Courses;
import com.login360.model.CoursesType;
import com.login360.services.CoursesService;
import com.login360.services.CoursesTypeService;
import com.login360.util.ExceptionMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class CoursesServiceImpl implements CoursesService {

	private final CoursesRepositoryImpl coursesRepositoryImpl;
	private final CoursesTypeService coursesTypeService;
	private final ModelMapper modelMapper;

	public CoursesServiceImpl(CoursesRepositoryImpl coursesRepositoryImpl, CoursesTypeService coursesTypeService,
			ModelMapper modelMapper) {
		this.coursesRepositoryImpl = coursesRepositoryImpl;
		this.coursesTypeService = coursesTypeService;
		this.modelMapper = modelMapper;
	}

	@Override
	public Courses saveOrUpdateCourses(CourseDto courseDto) {
		log.info("saveOrUpdateCourses");
		final CoursesType courseType = coursesTypeService.getCourseType(courseDto.getCoursesTypeCode().toUpperCase());
		if (courseType == null) {
			log.warn("Course type not found for code: {}", courseDto.getCoursesTypeCode());
			throw new RecordNotFoundException(ExceptionMessageUtil.COURSES_TYPE_NOT_FOUND);
		}
		try {
			final Courses course = modelMapper.map(courseDto, Courses.class);
			course.setCode(courseDto.getCode().toUpperCase());
			course.setCoursesType(courseType);
			course.setActive(courseDto.isActive());
			course.setProfile(courseDto.getProfile());
			return coursesRepositoryImpl.save(course);
		} catch (Exception e) {
			log.error("Error saving or updating course: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.COURSE_SAVE_FAILED);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<CourseDto> getAllCources() {
		log.info("getAllCourses");
		try {
			return coursesRepositoryImpl.findAllByOrderByIdDesc().stream().map(cource -> generateCourse(cource, true))
					.toList();
		} catch (Exception e) {
			log.error("Error fetching all courses: {}", e.getMessage());
			return Collections.emptyList();
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<CourseDto> getActiveCources() {
		log.info("getActiveCourses");
		try {
			return coursesRepositoryImpl.findAllByActive(true).stream().map(cource -> generateCourse(cource, false))
					.toList();
		} catch (Exception e) {
			log.error("Error fetching active courses: {}", e.getMessage());
			return Collections.emptyList();
		}
	}

	private CourseDto generateCourse(Courses course, boolean profile) {
		final CourseDto courseDto = new CourseDto();
		courseDto.setActive(course.isActive());
		courseDto.setCode(course.getCode());
		courseDto.setCoursesTypeCode(course.getCoursesType().getCode());
		courseDto.setCoursesTypeName(course.getCoursesType().getName());
		courseDto.setDescription(course.getDescription());
		courseDto.setDuration(course.getDuration());
		courseDto.setFees(course.getFees());
		courseDto.setId(course.getId());
		if (profile) {
			courseDto.setProfile(course.getProfile());
		}
		courseDto.setName(course.getName());
		return courseDto;
	}

	@Override
	@Transactional(readOnly = true)
	public Courses getCource(String courseCode) {
		log.info("getCourse");
		log.debug("Fetching course with code: {}", courseCode);
		try {
			final Courses course = coursesRepositoryImpl.findByCode(courseCode);
			if (course == null) {
				log.warn("Course not found for code: {}", courseCode);
				throw new RecordNotFoundException(ExceptionMessageUtil.COURSE_NOT_FOUND);
			}
			return course;
		} catch (RecordNotFoundException e) {
			log.error("Error fetching course by code: {} - {}", courseCode, e.getMessage());
			throw e;
		} catch (Exception e) {
			log.error("Error fetching course by code: {} - {}", courseCode, e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<Courses> getAll() {
		log.info("Fetching all courses");
		try {
			return coursesRepositoryImpl.findAll();
		} catch (Exception e) {
			log.error("Error fetching all courses: {}", e.getMessage());
			return Collections.emptyList();
		}
	}
}
