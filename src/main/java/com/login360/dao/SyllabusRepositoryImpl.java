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

import com.login360.model.Courses;
import com.login360.model.Syllabus;
import com.login360.repository.SyllabusRepositoryService;

@Component
public class SyllabusRepositoryImpl implements SyllabusRepositoryService {

	@Autowired
	private SyllabusRepositoryService syllabusRepositoryService;

	@Override
	public void flush() {

	}

	@Override
	public <S extends Syllabus> S saveAndFlush(S entity) {

		return null;
	}

	@Override
	public <S extends Syllabus> List<S> saveAllAndFlush(Iterable<S> entities) {

		return null;
	}

	@Override
	public void deleteAllInBatch(Iterable<Syllabus> entities) {

	}

	@Override
	public void deleteAllByIdInBatch(Iterable<Long> ids) {

	}

	@Override
	public void deleteAllInBatch() {

	}

	@Override
	public Syllabus getOne(Long id) {

		return null;
	}

	@SuppressWarnings("deprecation")
	@Override
	public Syllabus getById(Long id) {

		return syllabusRepositoryService.getById(id);
	}

	@Override
	public Syllabus getReferenceById(Long id) {

		return null;
	}

	@Override
	public <S extends Syllabus> List<S> findAll(Example<S> example) {

		return null;
	}

	@Override
	public <S extends Syllabus> List<S> findAll(Example<S> example, Sort sort) {

		return null;
	}

	@Override
	public <S extends Syllabus> List<S> saveAll(Iterable<S> entities) {

		return null;
	}

	@Override
	public List<Syllabus> findAll() {
		return syllabusRepositoryService.findAll();
	}

	@Override
	public List<Syllabus> findAllById(Iterable<Long> ids) {

		return null;
	}

	@Override
	public <S extends Syllabus> S save(S entity) {

		return syllabusRepositoryService.save(entity);
	}

	@Override
	public Optional<Syllabus> findById(Long id) {
		return syllabusRepositoryService.findById(id);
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
		syllabusRepositoryService.deleteById(id);
	}

	@Override
	public void delete(Syllabus entity) {

	}

	@Override
	public void deleteAllById(Iterable<? extends Long> ids) {

	}

	@Override
	public void deleteAll(Iterable<? extends Syllabus> entities) {

	}

	@Override
	public void deleteAll() {

	}

	@Override
	public List<Syllabus> findAll(Sort sort) {

		return null;
	}

	@Override
	public Page<Syllabus> findAll(Pageable pageable) {

		return null;
	}

	@Override
	public <S extends Syllabus> Optional<S> findOne(Example<S> example) {

		return Optional.empty();
	}

	@Override
	public <S extends Syllabus> Page<S> findAll(Example<S> example, Pageable pageable) {

		return null;
	}

	@Override
	public <S extends Syllabus> long count(Example<S> example) {

		return 0;
	}

	@Override
	public <S extends Syllabus> boolean exists(Example<S> example) {

		return false;
	}

	@Override
	public <S extends Syllabus, R> R findBy(Example<S> example, Function<FetchableFluentQuery<S>, R> queryFunction) {

		return null;
	}

	@Override
	public List<Syllabus> findBycourseAndStatus(Courses cource, String active) {
		return syllabusRepositoryService.findBycourseAndStatus(cource, active);
	}

}
