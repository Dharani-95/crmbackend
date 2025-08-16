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
import com.login360.model.Designation;
import com.login360.repository.DesignationRepositoryService;

@Component
public class DesignationRepositoryImpl implements DesignationRepositoryService {

	@Autowired
	private DesignationRepositoryService designationRepositoryService;

	@Override
	public void flush() {
		

	}

	@Override
	public <S extends Designation> S saveAndFlush(S entity) {
		
		return null;
	}

	@Override
	public <S extends Designation> List<S> saveAllAndFlush(Iterable<S> entities) {
		
		return null;
	}

	@Override
	public void deleteAllInBatch(Iterable<Designation> entities) {
		

	}

	@Override
	public void deleteAllByIdInBatch(Iterable<Long> ids) {
		

	}

	@Override
	public void deleteAllInBatch() {
		

	}

	@Override
	public Designation getOne(Long id) {
		
		return null;
	}

	@Override
	public Designation getById(Long id) {
		
		return null;
	}

	@Override
	public Designation getReferenceById(Long id) {
		
		return null;
	}

	@Override
	public <S extends Designation> List<S> findAll(Example<S> example) {
		
		return null;
	}

	@Override
	public <S extends Designation> List<S> findAll(Example<S> example, Sort sort) {
		
		return null;
	}

	@Override
	public <S extends Designation> List<S> saveAll(Iterable<S> entities) {
		
		return null;
	}

	@Override
	public List<Designation> findAll() {
		
		return designationRepositoryService.findAll();
	}

	@Override
	public List<Designation> findAllById(Iterable<Long> ids) {
		
		return null;
	}

	@Override
	public <S extends Designation> S save(S entity) {
		
		return designationRepositoryService.save(entity);
	}

	@Override
	public Optional<Designation> findById(Long id) {
		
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
	public void delete(Designation entity) {
		

	}

	@Override
	public void deleteAllById(Iterable<? extends Long> ids) {
		

	}

	@Override
	public void deleteAll(Iterable<? extends Designation> entities) {
		

	}

	@Override
	public void deleteAll() {
		

	}

	@Override
	public List<Designation> findAll(Sort sort) {
		
		return null;
	}

	@Override
	public Page<Designation> findAll(Pageable pageable) {
		
		return null;
	}

	@Override
	public <S extends Designation> Optional<S> findOne(Example<S> example) {
		
		return Optional.empty();
	}

	@Override
	public <S extends Designation> Page<S> findAll(Example<S> example, Pageable pageable) {
		
		return null;
	}

	@Override
	public <S extends Designation> long count(Example<S> example) {
		
		return 0;
	}

	@Override
	public <S extends Designation> boolean exists(Example<S> example) {
		
		return false;
	}

	@Override
	public <S extends Designation, R> R findBy(Example<S> example, Function<FetchableFluentQuery<S>, R> queryFunction) {
		
		return null;
	}

	@Override
	public List<Designation> findAllByDepartment(Department department) {
		return designationRepositoryService.findAllByDepartment(department);
	}

	@Override
	public Designation findByCode(String designCode) {
		return designationRepositoryService.findByCode(designCode);
	}

	@Override
	public List<Designation> findAllByDepartmentAndActive(Department department, boolean b) {
		return designationRepositoryService.findAllByDepartmentAndActive(department, b);
	}

	@Override
	public List<Designation> findAllByOrderByIdDesc() {
		return designationRepositoryService.findAllByOrderByIdDesc();
	}

}
