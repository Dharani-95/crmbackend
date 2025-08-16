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

import com.login360.model.Status;
import com.login360.repository.StatusRepositoryService;

@Component
public class StatusRepositoryImpl implements StatusRepositoryService {

	@Autowired
	private StatusRepositoryService statusRepositoryService;

	@Override
	public void flush() {
		

	}

	@Override
	public <S extends Status> S saveAndFlush(S entity) {
		
		return null;
	}

	@Override
	public <S extends Status> List<S> saveAllAndFlush(Iterable<S> entities) {
		
		return null;
	}

	@Override
	public void deleteAllInBatch(Iterable<Status> entities) {
		

	}

	@Override
	public void deleteAllByIdInBatch(Iterable<Long> ids) {
		

	}

	@Override
	public void deleteAllInBatch() {
		

	}

	@Override
	public Status getOne(Long id) {
		
		return null;
	}

	@Override
	public Status getById(Long id) {
		
		return null;
	}

	@Override
	public Status getReferenceById(Long id) {
		
		return null;
	}

	@Override
	public <S extends Status> List<S> findAll(Example<S> example) {
		
		return null;
	}

	@Override
	public <S extends Status> List<S> findAll(Example<S> example, Sort sort) {
		
		return null;
	}

	@Override
	public <S extends Status> List<S> saveAll(Iterable<S> entities) {
		
		return null;
	}

	@Override
	public List<Status> findAll() {
		
		return statusRepositoryService.findAll();
	}

	@Override
	public List<Status> findAllById(Iterable<Long> ids) {
		
		return null;
	}

	@Override
	public <S extends Status> S save(S entity) {
		
		return statusRepositoryService.save(entity);
	}

	@Override
	public Optional<Status> findById(Long id) {
		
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
	public void delete(Status entity) {
		

	}

	@Override
	public void deleteAllById(Iterable<? extends Long> ids) {
		

	}

	@Override
	public void deleteAll(Iterable<? extends Status> entities) {
		

	}

	@Override
	public void deleteAll() {
		

	}

	@Override
	public List<Status> findAll(Sort sort) {
		
		return null;
	}

	@Override
	public Page<Status> findAll(Pageable pageable) {
		
		return null;
	}

	@Override
	public <S extends Status> Optional<S> findOne(Example<S> example) {
		
		return Optional.empty();
	}

	@Override
	public <S extends Status> Page<S> findAll(Example<S> example, Pageable pageable) {
		
		return null;
	}

	@Override
	public <S extends Status> long count(Example<S> example) {
		
		return 0;
	}

	@Override
	public <S extends Status> boolean exists(Example<S> example) {
		
		return false;
	}

	@Override
	public <S extends Status, R> R findBy(Example<S> example, Function<FetchableFluentQuery<S>, R> queryFunction) {
		
		return null;
	}

	@Override
	public List<Status> findAllByActive(boolean b) {
		return statusRepositoryService.findAllByActive(b);
	}

	@Override
	public List<Status> findAllByOrderByIdDesc() {
		return statusRepositoryService.findAllByOrderByIdDesc();
	}


	@Override
	public List<Status> findAllByActiveOrderBySeriesAsc(boolean b) {
		return statusRepositoryService.findAllByActiveOrderBySeriesAsc(b);
	}

	@Override
	public Status findByCode(String statusCode) {
		return statusRepositoryService.findByCode(statusCode);
	}

}
