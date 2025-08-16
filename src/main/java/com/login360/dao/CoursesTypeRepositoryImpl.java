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

import com.login360.model.CoursesType;
import com.login360.repository.CoursesTypeRepositoryService;

@Component
public class CoursesTypeRepositoryImpl implements CoursesTypeRepositoryService {
	
	@Autowired
	private CoursesTypeRepositoryService coursesTypeRepositoryService;

	@Override
	public void flush() {
		
		
	}

	@Override
	public <S extends CoursesType> S saveAndFlush(S entity) {
		
		return null;
	}

	@Override
	public <S extends CoursesType> List<S> saveAllAndFlush(Iterable<S> entities) {
		
		return null;
	}

	@Override
	public void deleteAllInBatch(Iterable<CoursesType> entities) {
		
		
	}

	@Override
	public void deleteAllByIdInBatch(Iterable<Long> ids) {
		
		
	}

	@Override
	public void deleteAllInBatch() {
		
		
	}

	@Override
	public CoursesType getOne(Long id) {
		
		return null;
	}

	@Override
	public CoursesType getById(Long id) {
		
		return null;
	}

	@Override
	public CoursesType getReferenceById(Long id) {
		
		return null;
	}

	@Override
	public <S extends CoursesType> List<S> findAll(Example<S> example) {
		
		return null;
	}

	@Override
	public <S extends CoursesType> List<S> findAll(Example<S> example, Sort sort) {
		
		return null;
	}

	@Override
	public <S extends CoursesType> List<S> saveAll(Iterable<S> entities) {
		
		return null;
	}

	@Override
	public List<CoursesType> findAll() {
		
		return null;
	}

	@Override
	public List<CoursesType> findAllById(Iterable<Long> ids) {
		
		return null;
	}

	@Override
	public <S extends CoursesType> S save(S entity) {
		
		return coursesTypeRepositoryService.save(entity);
	}

	@Override
	public Optional<CoursesType> findById(Long id) {
		
		return Optional.empty();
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
		
		
	}

	@Override
	public void delete(CoursesType entity) {
		
		
	}

	@Override
	public void deleteAllById(Iterable<? extends Long> ids) {
		
		
	}

	@Override
	public void deleteAll(Iterable<? extends CoursesType> entities) {
		
		
	}

	@Override
	public void deleteAll() {
		
		
	}

	@Override
	public List<CoursesType> findAll(Sort sort) {
		
		return null;
	}

	@Override
	public Page<CoursesType> findAll(Pageable pageable) {
		
		return null;
	}

	@Override
	public <S extends CoursesType> Optional<S> findOne(Example<S> example) {
		
		return Optional.empty();
	}

	@Override
	public <S extends CoursesType> Page<S> findAll(Example<S> example, Pageable pageable) {
		
		return null;
	}

	@Override
	public <S extends CoursesType> long count(Example<S> example) {
		
		return 0;
	}

	@Override
	public <S extends CoursesType> boolean exists(Example<S> example) {
		
		return false;
	}

	@Override
	public <S extends CoursesType, R> R findBy(Example<S> example, Function<FetchableFluentQuery<S>, R> queryFunction) {
		
		return null;
	}

	@Override
	public List<CoursesType> findAllByActive(boolean b) {
		return coursesTypeRepositoryService.findAllByActive(b);
	}

	@Override
	public List<CoursesType> findAllByOrderByIdDesc() {
		return coursesTypeRepositoryService.findAllByOrderByIdDesc();
	}

	@Override
	public CoursesType findBycode(String typeCode) {
		return coursesTypeRepositoryService.findBycode(typeCode);
	}



}
