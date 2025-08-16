package com.login360.services.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 

import com.login360.dao.SyllabusRepositoryImpl;
import com.login360.dao.SyllabusTopicsRepositoryImpl;
import com.login360.dto.SyllabusDto;
import com.login360.dto.SyllabusTopicsDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.exception.RecordNotFoundException;
import com.login360.model.Syllabus;
import com.login360.model.SyllabusTopics;
import com.login360.services.CoursesService;
import com.login360.services.SyllabusService;
import com.login360.util.ConstUtil;
import com.login360.util.ExceptionMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class SyllabusServiceImpl implements SyllabusService {

	private final SyllabusRepositoryImpl syllabusRepositoryImpl;
	private final SyllabusTopicsRepositoryImpl syllabusTopicsRepositoryImpl;
	private final ModelMapper modelMapper;
	private final CoursesService coursesService;

	public SyllabusServiceImpl(SyllabusRepositoryImpl syllabusRepositoryImpl,
			SyllabusTopicsRepositoryImpl syllabusTopicsRepositoryImpl, ModelMapper modelMapper,
			CoursesService coursesService) {
		this.syllabusRepositoryImpl = syllabusRepositoryImpl;
		this.syllabusTopicsRepositoryImpl = syllabusTopicsRepositoryImpl;
		this.modelMapper = modelMapper;
		this.coursesService = coursesService;
	}

	@Override
	public boolean saveSyllabus(SyllabusDto syllabusDto) {
		log.info("saveSyllabus");
		try {
			final Syllabus syllabus = mapToSyllabusEntity(syllabusDto);
			final Syllabus savedSyllabus = syllabusRepositoryImpl.save(syllabus);
			syllabusDto.getListSyllabusTopic().forEach(topic -> saveSyllabusTopics(topic, savedSyllabus));
			return true;
		} catch (Exception e) {
			log.error("Error saving syllabus: {}", e.getMessage());
			return false;
		}
	}

	private Syllabus mapToSyllabusEntity(SyllabusDto syllabusDto) {
		final Syllabus syllabus = new Syllabus();
		syllabus.setId(syllabusDto.getId());
		syllabus.setDescription(syllabusDto.getDescription());
		syllabus.setTitle(syllabusDto.getTitle());
		syllabus.setCourse(coursesService.getCource(syllabusDto.getCourseCode()));
		syllabus.setStatus(syllabusDto.getStatus());
		return syllabus;
	}

	public SyllabusTopics saveSyllabusTopics(SyllabusTopicsDto syl, Syllabus sylla) {
		try {
			final SyllabusTopics syllabusTopics = modelMapper.map(syl, SyllabusTopics.class);
			syllabusTopics.setSyllabus(sylla);
			return syllabusTopicsRepositoryImpl.save(syllabusTopics);
		} catch (Exception e) {
			log.error("Error saving syllabus topic: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<SyllabusDto> getAllSyllabus() {
		log.info("getAllSyllabus");
		try {
			return syllabusRepositoryImpl.findAll().stream().sorted(Comparator.comparingLong(Syllabus::getId))
					.map(this::frameSyllabusResponse).toList();
		} catch (Exception e) {
			log.error("Error fetching all syllabi: {}", e.getMessage());
			return Collections.emptyList();
		}
	}

	private SyllabusDto frameSyllabusResponse(Syllabus syllabus) {
		final SyllabusDto syllabusDto = modelMapper.map(syllabus, SyllabusDto.class);
		if (syllabus.getCourse() != null) {
			syllabusDto.setCourseCode(syllabus.getCourse().getCode());
			syllabusDto.setCourseName(syllabus.getCourse().getName());
		}
		return syllabusDto;
	}

	@Override
	@Transactional(readOnly = true)
	public List<SyllabusTopicsDto> getAllTopicsBySyllabus(long id) {
		log.info("getAllTopicsBySyllabus");
		try {
			final Syllabus syllabus = syllabusRepositoryImpl.findById(id)
					.orElseThrow(() -> new RecordNotFoundException(ExceptionMessageUtil.SYLLABUS_NOT_FOUND));

			return syllabusTopicsRepositoryImpl.findBysyllabus(syllabus).stream()
					.sorted(Comparator.comparingDouble(data -> Double.parseDouble(data.getTopicNumber())))
					.map(this::mapToSyllabusTopicsDto).toList();
		} catch (Exception e) {
			log.error("Error fetching topics for syllabus: {}", e.getMessage());
			return Collections.emptyList();
		}
	}

	private SyllabusTopicsDto mapToSyllabusTopicsDto(SyllabusTopics topic) {
		final SyllabusTopicsDto topicDto = modelMapper.map(topic, SyllabusTopicsDto.class);
		topicDto.setSyllabusId(topic.getSyllabus().getId());
		return topicDto;
	}

	@Override
	public boolean deleteTopic(long id) {
		try {
			syllabusTopicsRepositoryImpl.deleteById(id);
			return true;
		} catch (Exception e) {
			log.error("Error deleting syllabus topic: {}", e.getMessage());
			return false;
		}
	}

	@Override
	public SyllabusTopics updateSyllabusTopics(SyllabusTopicsDto syl) {
		log.debug("updateSyllabusTopics");
		try {
			final Syllabus syllabus = syllabusRepositoryImpl.findById(syl.getSyllabusId())
					.orElseThrow(() -> new RecordNotFoundException(ExceptionMessageUtil.SYLLABUS_NOT_FOUND));

			final SyllabusTopics syllabusTopics = modelMapper.map(syl, SyllabusTopics.class);
			syllabusTopics.setSyllabus(syllabus);
			return syllabusTopicsRepositoryImpl.save(syllabusTopics);
		} catch (Exception e) {
			log.error("Error updating syllabus topic: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public Syllabus getSyllabus(long syllabusId) {
		log.info("getSyllabus");
		try {
			return syllabusRepositoryImpl.findById(syllabusId)
					.orElseThrow(() -> new RecordNotFoundException(ExceptionMessageUtil.SYLLABUS_NOT_FOUND));
		} catch (Exception e) {
			log.error("Error fetching syllabus: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}

	@Override
	public List<SyllabusDto> getSyllabusByCourse(String courseCode) {
		try {
			return syllabusRepositoryImpl.findBycourseAndStatus(coursesService.getCource(courseCode), ConstUtil.ACTIVE)
					.stream().map(this::frameSyllabusResponse).toList();
		} catch (Exception e) {
			log.error("Error fetching syllabi by course: {}", e.getMessage());
			return new ArrayList<>();
		}
	}

	@Override
	@Transactional(readOnly = true)
	public SyllabusTopics getTopic(long topicId) {
		try {
			return syllabusTopicsRepositoryImpl.findById(topicId)
					.orElseThrow(() -> new RecordNotFoundException(ExceptionMessageUtil.SYLLABUS_NOT_FOUND));
		} catch (Exception e) {
			log.error("Error fetching syllabus topic: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}

	@Override
	public boolean deleteSyllabus(long id) {
		try {
			final Syllabus syllabus = syllabusRepositoryImpl.findById(id)
					.orElseThrow(() -> new RecordNotFoundException(ExceptionMessageUtil.SYLLABUS_NOT_FOUND));
			syllabusTopicsRepositoryImpl.deleteBysyllabus(syllabus);
			syllabusRepositoryImpl.deleteById(id);
			return true;
		} catch (Exception e) {
			log.error("Error deleting syllabus: {}", e.getMessage());
			return false;
		}
	}
}
