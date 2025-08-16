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
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

import com.login360.model.Leads;
import com.login360.repository.LeadsRepositoryService;

@Component
public class LeadsRepositoryImpl implements LeadsRepositoryService {
	
	@Autowired
	private LeadsRepositoryService leadsRepositoryService;

	@Override
	public void flush() {
		

	}

	@Override
	public <S extends Leads> S saveAndFlush(S entity) {
		
		return null;
	}

	@Override
	public <S extends Leads> List<S> saveAllAndFlush(Iterable<S> entities) {
		
		return null;
	}

	@Override
	public void deleteAllInBatch(Iterable<Leads> entities) {
		

	}

	@Override
	public void deleteAllByIdInBatch(Iterable<Long> ids) {
		

	}

	@Override
	public void deleteAllInBatch() {
		

	}

	@Override
	public Leads getOne(Long id) {
		
		return null;
	}

	@Override
	public Leads getById(Long id) {
		
		return null;
	}

	@Override
	public Leads getReferenceById(Long id) {
		
		return null;
	}

	@Override
	public <S extends Leads> List<S> findAll(Example<S> example) {
		
		return null;
	}

	@Override
	public <S extends Leads> List<S> findAll(Example<S> example, Sort sort) {
		
		return null;
	}

	@Override
	public <S extends Leads> List<S> saveAll(Iterable<S> entities) {
		
		return null;
	}

	@Override
	public List<Leads> findAll() {
		
		return null;
	}

	@Override
	public List<Leads> findAllById(Iterable<Long> ids) {
		
		return null;
	}

	@Override
	public <S extends Leads> S save(S entity) {
		return leadsRepositoryService.save(entity);
	}

	@Override
	public Optional<Leads> findById(Long id) {
		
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
	public void delete(Leads entity) {
		

	}

	@Override
	public void deleteAllById(Iterable<? extends Long> ids) {
		

	}

	@Override
	public void deleteAll(@NonNull Iterable<? extends Leads> entities) {
		

	}

	@Override
	public void deleteAll() {
		

	}

	@Override
	public List<Leads> findAll(Sort sort) {
		
		return null;
	}

	@Override
	public Page<Leads> findAll(Pageable pageable) {
		
		return null;
	}

	@Override
	public <S extends Leads> Optional<S> findOne(Example<S> example) {
		
		return Optional.empty();
	}

	@Override
	public <S extends Leads> Page<S> findAll(Example<S> example, Pageable pageable) {
		
		return null;
	}

	@Override
	public <S extends Leads> long count(Example<S> example) {
		
		return 0;
	}

	@Override
	public <S extends Leads> boolean exists(Example<S> example) {
		
		return false;
	}

	@Override
	public <S extends Leads, R> R findBy(Example<S> example, Function<FetchableFluentQuery<S>, R> queryFunction) {
		
		return null;
	}

	@Override
	public List<Leads> findAllByOrderByIdDesc() {
		return leadsRepositoryService.findAllByOrderByIdDesc();
	}

	@Override
	public List<Leads> findAllByActive(boolean b) {
		return leadsRepositoryService.findAllByActive(b);
	}

	@Override
	public Leads findByCode(String code) {
		return leadsRepositoryService.findByCode(code);
	}

}
