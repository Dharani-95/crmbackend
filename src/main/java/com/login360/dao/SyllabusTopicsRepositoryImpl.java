package com.login360.dao;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery.FetchableFluentQuery;
import org.springframework.stereotype.Component;

import com.login360.model.Syllabus;
import com.login360.model.SyllabusTopics;
import com.login360.repository.SyllabusTopicsRepositoryService;

@Component
public class SyllabusTopicsRepositoryImpl implements SyllabusTopicsRepositoryService {

	@Autowired
	private SyllabusTopicsRepositoryService syllabusTopicsRepositoryService;

	@Override
	public void flush() {
		

	}

	@Override
	public <S extends SyllabusTopics> S saveAndFlush(S entity) {
		
		return null;
	}

	@Override
	public <S extends SyllabusTopics> List<S> saveAllAndFlush(Iterable<S> entities) {
		
		return null;
	}

	@Override
	public void deleteAllInBatch(Iterable<SyllabusTopics> entities) {
		

	}

	@Override
	public void deleteAllByIdInBatch(Iterable<Long> ids) {
		

	}

	@Override
	public void deleteAllInBatch() {
		

	}

	@Override
	public SyllabusTopics getOne(Long id) {
		
		return null;
	}

	@SuppressWarnings("deprecation")
	@Override
	public SyllabusTopics getById(Long id) {
		
		return syllabusTopicsRepositoryService.getById(id);
	}

	@Override
	public SyllabusTopics getReferenceById(Long id) {
		
		return null;
	}

	@Override
	public <S extends SyllabusTopics> List<S> findAll(Example<S> example) {
		
		return null;
	}

	@Override
	public <S extends SyllabusTopics> List<S> findAll(Example<S> example, Sort sort) {
		
		return null;
	}

	@Override
	public <S extends SyllabusTopics> List<S> saveAll(Iterable<S> entities) {
		
		return null;
	}

	@Override
	public List<SyllabusTopics> findAll() {
		
		return null;
	}

	@Override
	public List<SyllabusTopics> findAllById(Iterable<Long> ids) {
		
		return null;
	}

	@Override
	public <S extends SyllabusTopics> S save(S entity) {
		
		return syllabusTopicsRepositoryService.save(entity);
	}

	@Override
	public Optional<SyllabusTopics> findById(Long id) {
		
		return syllabusTopicsRepositoryService.findById(id);
	}

	@Override
	public boolean existsById(Long id) {
		
		return false;
	}

	@Override
	public long count() {
		
		return 0;
	}

	@Override
	public void deleteById(Long id) {
		syllabusTopicsRepositoryService.deleteById(id);
	}

	@Override
	public void delete(SyllabusTopics entity) {
		

	}

	@Override
	public void deleteAllById(Iterable<? extends Long> ids) {
		

	}

	@Override
	public void deleteAll(Iterable<? extends SyllabusTopics> entities) {
		

	}

	@Override
	public void deleteAll() {
		

	}

	@Override
	public List<SyllabusTopics> findAll(Sort sort) {
		
		return null;
	}

	@Override
	public Page<SyllabusTopics> findAll(Pageable pageable) {
		
		return null;
	}

	@Override
	public <S extends SyllabusTopics> Optional<S> findOne(Example<S> example) {
		
		return Optional.empty();
	}

	@Override
	public <S extends SyllabusTopics> Page<S> findAll(Example<S> example, Pageable pageable) {
		
		return null;
	}

	@Override
	public <S extends SyllabusTopics> long count(Example<S> example) {
		
		return 0;
	}

	@Override
	public <S extends SyllabusTopics> boolean exists(Example<S> example) {
		
		return false;
	}

	@Override
	public <S extends SyllabusTopics, R> R findBy(Example<S> example,
			Function<FetchableFluentQuery<S>, R> queryFunction) {

		return null;
	}

	@Override
	public List<SyllabusTopics> findBysyllabus(Syllabus syllabus) {
		return syllabusTopicsRepositoryService.findBysyllabus(syllabus);
	}

	@Override
	public void deleteByid(long id) {
		syllabusTopicsRepositoryService.deleteByid(id);
	}

	@Override
	public void deleteBysyllabus(Syllabus syllabus) {
		 syllabusTopicsRepositoryService.deleteBysyllabus(syllabus);
	}

}
