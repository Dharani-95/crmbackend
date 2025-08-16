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

import com.login360.model.Customers;
import com.login360.model.Followup;
import com.login360.repository.FollowupRepositoryService;

@Component
public class FollowupRepositoryImpl implements FollowupRepositoryService {

    @Autowired
    private FollowupRepositoryService followupRepositoryService;

	@Override
	public void flush() {
		
		
	}

	@Override
	public <S extends Followup> S saveAndFlush(S entity) {
		
		return null;
	}

	@Override
	public <S extends Followup> List<S> saveAllAndFlush(Iterable<S> entities) {
		
		return null;
	}

	@Override
	public void deleteAllInBatch(Iterable<Followup> entities) {
		
		
	}

	@Override
	public void deleteAllByIdInBatch(Iterable<Long> ids) {
		
		
	}

	@Override
	public void deleteAllInBatch() {
		
		
	}

	@Override
	public Followup getOne(Long id) {
		
		return null;
	}

	@Override
	public Followup getById(Long id) {
		
		return null;
	}

	@Override
	public Followup getReferenceById(Long id) {
		
		return null;
	}

	@Override
	public <S extends Followup> List<S> findAll(Example<S> example) {
		
		return null;
	}

	@Override
	public <S extends Followup> List<S> findAll(Example<S> example, Sort sort) {
		
		return null;
	}

	@Override
	public <S extends Followup> List<S> saveAll(Iterable<S> entities) {
		
		return null;
	}

	@Override
	public List<Followup> findAll() {
		
		return null;
	}

	@Override
	public List<Followup> findAllById(Iterable<Long> ids) {
		
		return null;
	}

	@Override
	public <S extends Followup> S save(S entity) {
		
		return followupRepositoryService.save(entity);
	}

	@Override
	public Optional<Followup> findById(Long id) {
		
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
	public void delete(Followup entity) {
		
		
	}

	@Override
	public void deleteAllById(Iterable<? extends Long> ids) {
		
		
	}

	@Override
	public void deleteAll(Iterable<? extends Followup> entities) {
		
		
	}

	@Override
	public void deleteAll() {
		
		
	}

	@Override
	public List<Followup> findAll(Sort sort) {
		
		return null;
	}

	@Override
	public Page<Followup> findAll(Pageable pageable) {
		
		return null;
	}

	@Override
	public <S extends Followup> Optional<S> findOne(Example<S> example) {
		
		return Optional.empty();
	}

	@Override
	public <S extends Followup> Page<S> findAll(Example<S> example, Pageable pageable) {
		
		return null;
	}

	@Override
	public <S extends Followup> long count(Example<S> example) {
		
		return 0;
	}

	@Override
	public <S extends Followup> boolean exists(Example<S> example) {
		
		return false;
	}

	@Override
	public <S extends Followup, R> R findBy(Example<S> example, Function<FetchableFluentQuery<S>, R> queryFunction) {
		
		return null;
	}

	@Override
	public List<Followup> findByCustomer(Customers customer) {
		
		return followupRepositoryService.findByCustomer(customer);
	}

	@Override
	public List<Followup> findByFdate(String fdate) {
		return followupRepositoryService.findByFdate(fdate);
	}

	@Override
	public void deleteBycustomer(Customers customers) {
		followupRepositoryService.deleteBycustomer(customers);
	}

	@Override
	public List<Followup> findByfdateStartingWith(String date) {
		return followupRepositoryService.findByfdateStartingWith(date);
	}

	@Override
	public Followup getCustomerLastFollowup(Customers customers) {
		return followupRepositoryService.getCustomerLastFollowup(customers);
	}

  
}
