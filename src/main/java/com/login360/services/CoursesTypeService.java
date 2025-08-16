package com.login360.services;

import java.util.List;

import com.login360.dto.CoursesTypeDto;
import com.login360.model.CoursesType;

public interface CoursesTypeService {

	CoursesType saveOrUpdateCourcesType(CoursesTypeDto coursesTypeDto);

	List<CoursesTypeDto> getActiveCoursesType();

	List<CoursesTypeDto> getAllCoursesType();

	CoursesType getCourseType(String typeCode);

}
