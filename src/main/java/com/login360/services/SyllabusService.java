package com.login360.services;

import java.util.List;

import com.login360.dto.SyllabusDto;
import com.login360.dto.SyllabusTopicsDto;
import com.login360.model.Syllabus;
import com.login360.model.SyllabusTopics;

public interface SyllabusService {

	boolean saveSyllabus(SyllabusDto syllabusDto);

	List<SyllabusDto> getAllSyllabus();

	List<SyllabusTopicsDto> getAllTopicsBySyllabus(long id);

	SyllabusTopics updateSyllabusTopics(SyllabusTopicsDto syllabusTopicsDto);

	boolean deleteTopic(long id);

	Syllabus getSyllabus(long syllabusId);

	List<SyllabusDto> getSyllabusByCourse(String courseCode);

	SyllabusTopics getTopic(long topicId);

	boolean deleteSyllabus(long id);

}
