package com.login360.services.impl;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 

import com.login360.dao.CoursesTypeRepositoryImpl;
import com.login360.dto.CoursesTypeDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.exception.RecordNotFoundException;
import com.login360.model.CoursesType;
import com.login360.services.CoursesTypeService;
import com.login360.util.ExceptionMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class CoursesTypeServiceImpl implements CoursesTypeService {
	private final ModelMapper modelMapper;
	private final CoursesTypeRepositoryImpl coursesTypeRepositoryImpl;

	public CoursesTypeServiceImpl(ModelMapper modelMapper, CoursesTypeRepositoryImpl coursesTypeRepositoryImpl) {
		this.modelMapper = modelMapper;
		this.coursesTypeRepositoryImpl = coursesTypeRepositoryImpl;
	}

	@Override
	public CoursesType saveOrUpdateCourcesType(CoursesTypeDto coursesTypeDto) {
		log.info("saveOrUpdateCoursesType");
		try {
			final CoursesType coursesType = convertToEntity(coursesTypeDto);
			coursesType.setCode(coursesTypeDto.getCode().toUpperCase());
			return coursesTypeRepositoryImpl.save(coursesType);
		} catch (RecordNotFoundException e) {
			log.error("Course Type not found: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.COURSES_TYPE_SAVE_FAILED);
		} catch (Exception e) {
			log.error("Error occurred while saving or updating course type: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.COURSES_TYPE_SAVE_FAILED);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public CoursesType getCourseType(String typeCode) {
		log.info("getCourseType");
		log.debug("getCourseType code {}", typeCode);
		try {
			final CoursesType courseType = coursesTypeRepositoryImpl.findBycode(typeCode);
			if (courseType == null) {
				throw new RecordNotFoundException(ExceptionMessageUtil.COURSES_TYPE_NOT_FOUND);
			}
			return courseType;
		} catch (RecordNotFoundException e) {
			log.error("Course Type not found: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.COURSES_TYPE_NOT_FOUND);
		} catch (Exception e) {
			log.error("Error occurred while fetching course type: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<CoursesTypeDto> getAllCoursesType() {
		log.info("getAllCoursesType");
		try {
			return coursesTypeRepositoryImpl.findAllByOrderByIdDesc().stream().map(this::convertToDto).toList();
		} catch (Exception e) {
			log.error("Error occurred while fetching all courses types: {}", e.getMessage());
			return new ArrayList<>();
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<CoursesTypeDto> getActiveCoursesType() {
		log.info("getActiveCoursesType");
		try {
			return coursesTypeRepositoryImpl.findAllByActive(true).stream().map(this::convertToDto).toList();
		} catch (Exception e) {
			log.error("Error occurred while fetching active courses types: {}", e.getMessage());
			return new ArrayList<>();
		}
	}

	private CoursesType convertToEntity(CoursesTypeDto coursesTypeDto) {
		return modelMapper.map(coursesTypeDto, CoursesType.class);
	}

	private CoursesTypeDto convertToDto(CoursesType coursesType) {
		return modelMapper.map(coursesType, CoursesTypeDto.class);
	}
}
