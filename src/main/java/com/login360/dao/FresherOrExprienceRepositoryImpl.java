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

import com.login360.model.FresherOrExprience;
import com.login360.repository.FresherOrExprienceRepositoryService;

@Component
public class FresherOrExprienceRepositoryImpl implements FresherOrExprienceRepositoryService {
	
	@Autowired
	private FresherOrExprienceRepositoryService fresherOrExprienceRepositoryService;

	@Override
	public void flush() {
		

	}

	@Override
	public <S extends FresherOrExprience> S saveAndFlush(S entity) {
		
		return null;
	}

	@Override
	public <S extends FresherOrExprience> List<S> saveAllAndFlush(Iterable<S> entities) {
		
		return null;
	}

	@Override
	public void deleteAllInBatch(Iterable<FresherOrExprience> entities) {
		

	}

	@Override
	public void deleteAllByIdInBatch(Iterable<Long> ids) {
		

	}

	@Override
	public void deleteAllInBatch() {
		

	}

	@Override
	public FresherOrExprience getOne(Long id) {
		
		return null;
	}

	@Override
	public FresherOrExprience getById(Long id) {
		
		return null;
	}

	@Override
	public FresherOrExprience getReferenceById(Long id) {
		
		return null;
	}

	@Override
	public <S extends FresherOrExprience> List<S> findAll(Example<S> example) {
		
		return null;
	}

	@Override
	public <S extends FresherOrExprience> List<S> findAll(Example<S> example, Sort sort) {
		
		return null;
	}

	@Override
	public <S extends FresherOrExprience> List<S> saveAll(Iterable<S> entities) {
		
		return null;
	}

	@Override
	public List<FresherOrExprience> findAll() {
		
		return null;
	}

	@Override
	public List<FresherOrExprience> findAllById(Iterable<Long> ids) {
		
		return null;
	}

	@Override
	public <S extends FresherOrExprience> S save(S entity) {
		return fresherOrExprienceRepositoryService.save(entity);
	}

	@Override
	public Optional<FresherOrExprience> findById(Long id) {
		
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
	public void delete(FresherOrExprience entity) {
		

	}

	@Override
	public void deleteAllById(Iterable<? extends Long> ids) {
		

	}

	@Override
	public void deleteAll(Iterable<? extends FresherOrExprience> entities) {
		

	}

	@Override
	public void deleteAll() {
		

	}

	@Override
	public List<FresherOrExprience> findAll(Sort sort) {
		
		return null;
	}

	@Override
	public Page<FresherOrExprience> findAll(Pageable pageable) {
		
		return null;
	}

	@Override
	public <S extends FresherOrExprience> Optional<S> findOne(Example<S> example) {
		
		return Optional.empty();
	}

	@Override
	public <S extends FresherOrExprience> Page<S> findAll(Example<S> example, Pageable pageable) {
		
		return null;
	}

	@Override
	public <S extends FresherOrExprience> long count(Example<S> example) {
		
		return 0;
	}

	@Override
	public <S extends FresherOrExprience> boolean exists(Example<S> example) {
		
		return false;
	}

	@Override
	public <S extends FresherOrExprience, R> R findBy(Example<S> example,
			Function<FetchableFluentQuery<S>, R> queryFunction) {
		
		return null;
	}
	

	@Override
	public List<FresherOrExprience> findAllByOrderByIdDesc() {
		return fresherOrExprienceRepositoryService.findAllByOrderByIdDesc();
	}

	@Override
	public List<FresherOrExprience> findAllByActive(boolean b) {
		
		return fresherOrExprienceRepositoryService.findAllByActive(b);
	}

	@Override
	public FresherOrExprience findByCode(String code) {
		return fresherOrExprienceRepositoryService.findByCode(code);
	}

}
