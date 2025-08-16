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

import com.login360.model.Department;
import com.login360.repository.DepartmentRepositoryService;

@Component
public class DepartmentRepositoryImpl implements DepartmentRepositoryService {

	@Autowired
	private DepartmentRepositoryService departmentRepositoryService;

	@Override
	public void flush() {
		

	}

	@Override
	public <S extends Department> S saveAndFlush(S entity) {
		
		return null;
	}

	@Override
	public <S extends Department> List<S> saveAllAndFlush(Iterable<S> entities) {
		
		return null;
	}

	@Override
	public void deleteAllInBatch(Iterable<Department> entities) {
		

	}

	@Override
	public void deleteAllByIdInBatch(Iterable<Long> ids) {
		

	}

	@Override
	public void deleteAllInBatch() {
		

	}

	@Override
	public Department getOne(Long id) {
		
		return null;
	}

	@Override
	public Department getById(Long id) {
		
		return null;
	}

	@Override
	public Department getReferenceById(Long id) {
		
		return null;
	}

	@Override
	public <S extends Department> List<S> findAll(Example<S> example) {
		
		return null;
	}

	@Override
	public <S extends Department> List<S> findAll(Example<S> example, Sort sort) {
		
		return null;
	}

	@Override
	public <S extends Department> List<S> saveAll(Iterable<S> entities) {
		
		return null;
	}

	@Override
	public List<Department> findAll() {
		return departmentRepositoryService.findAll();
	}

	@Override
	public List<Department> findAllById(Iterable<Long> ids) {
		
		return null;
	}

	@Override
	public <S extends Department> S save(S entity) {
		return departmentRepositoryService.save(entity);
	}

	@Override
	public Optional<Department> findById(Long id) {
		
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
	public void delete(Department entity) {
		

	}

	@Override
	public void deleteAllById(Iterable<? extends Long> ids) {
		

	}

	@Override
	public void deleteAll(Iterable<? extends Department> entities) {
		

	}

	@Override
	public void deleteAll() {
		

	}

	@Override
	public List<Department> findAll(Sort sort) {
		
		return null;
	}

	@Override
	public Page<Department> findAll(Pageable pageable) {
		
		return null;
	}

	@Override
	public <S extends Department> Optional<S> findOne(Example<S> example) {
		
		return Optional.empty();
	}

	@Override
	public <S extends Department> Page<S> findAll(Example<S> example, Pageable pageable) {
		
		return null;
	}

	@Override
	public <S extends Department> long count(Example<S> example) {
		
		return 0;
	}

	@Override
	public <S extends Department> boolean exists(Example<S> example) {
		
		return false;
	}

	@Override
	public <S extends Department, R> R findBy(Example<S> example, Function<FetchableFluentQuery<S>, R> queryFunction) {
		
		return null;
	}

	@Override
	public Optional<Department> findByCode(String deptCode) {
		return departmentRepositoryService.findByCode(deptCode);
	}

	@Override
	public List<Department> findAllByActive(boolean b) {
		return departmentRepositoryService.findAllByActive(b);
	}

	@Override
	public List<Department> findAllByOrderByIdDesc() {
		return departmentRepositoryService.findAllByOrderByIdDesc();
	}

}
