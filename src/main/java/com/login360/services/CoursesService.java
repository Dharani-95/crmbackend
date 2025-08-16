package com.login360.services;

import java.util.List;

import com.login360.dto.CourseDto;
import com.login360.model.Courses;

public interface CoursesService {

	Courses saveOrUpdateCourses(CourseDto courseDto);

	List<CourseDto> getAllCources();

	List<CourseDto> getActiveCources();

	Courses getCource(String courseCode);
	
	List<Courses> getAll();

}
