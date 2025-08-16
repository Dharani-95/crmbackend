package com.login360.dao;

import java.util.Collections;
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

import com.login360.model.Branch;
import com.login360.repository.BranchRepositoryService;

@Component
public class BranchRepositoryImpl implements BranchRepositoryService {

	@Autowired
	private BranchRepositoryService branchRepositoryService;

	@Override
	public void flush() {
		// TODO Auto-generated method stub

	}

	@Override
	public <S extends Branch> S saveAndFlush(S entity) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public <S extends Branch> List<S> saveAllAndFlush(Iterable<S> entities) {
		// TODO Auto-generated method stub
		return Collections.emptyList();
	}

	@Override
	public void deleteAllInBatch(Iterable<Branch> entities) {
		// TODO Auto-generated method stub

	}

	@Override
	public void deleteAllByIdInBatch(Iterable<Long> ids) {
		// TODO Auto-generated method stub

	}

	@Override
	public void deleteAllInBatch() {
		// TODO Auto-generated method stub

	}

	@Override
	public Branch getOne(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Branch getById(Long id) {
		// TODO Auto-generated method stub
		return branchRepositoryService.getById(id);
	}

	@Override
	public Branch getReferenceById(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public <S extends Branch> List<S> findAll(Example<S> example) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public <S extends Branch> List<S> findAll(Example<S> example, Sort sort) {
		// TODO Auto-generated method stub
		return Collections.emptyList();
	}

	@Override
	public <S extends Branch> List<S> saveAll(Iterable<S> entities) {
		// TODO Auto-generated method stub
		return Collections.emptyList();
	}

	@Override
	public List<Branch> findAll() {

		return branchRepositoryService.findAll();
	}

	@Override
	public List<Branch> findAllById(Iterable<Long> ids) {
		// TODO Auto-generated method stub
		return Collections.emptyList();
	}

	@Override
	public <S extends Branch> S save(S entity) {
		return branchRepositoryService.save(entity);
	}

	@Override
	public Optional<Branch> findById(Long id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public boolean existsById(Long id) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public long count() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void deleteById(Long id) {
		branchRepositoryService.deleteById(id);

	}

	@Override
	public void delete(Branch entity) {
		// TODO Auto-generated method stub

	}

	@Override
	public void deleteAllById(Iterable<? extends Long> ids) {
		// TODO Auto-generated method stub

	}

	@Override
	public void deleteAll(Iterable<? extends Branch> entities) {
		// TODO Auto-generated method stub

	}

	@Override
	public void deleteAll() {
		// TODO Auto-generated method stub

	}

	@Override
	public List<Branch> findAll(Sort sort) {
		// TODO Auto-generated method stub
		return Collections.emptyList();
	}

	@Override
	public Page<Branch> findAll(Pageable pageable) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public <S extends Branch> Optional<S> findOne(Example<S> example) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public <S extends Branch> Page<S> findAll(Example<S> example, Pageable pageable) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public <S extends Branch> long count(Example<S> example) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public <S extends Branch> boolean exists(Example<S> example) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public <S extends Branch, R> R findBy(Example<S> example, Function<FetchableFluentQuery<S>, R> queryFunction) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Branch findByBranchCode(String branchCode) {
		return branchRepositoryService.findByBranchCode(branchCode);
	}

}
