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

import com.login360.model.Batches;
import com.login360.model.Customers;
import com.login360.model.StudentOnboard;
import com.login360.repository.StudentOnboardRepositoryService;

@Component
public class StudentOnboardRepositoryImpl implements StudentOnboardRepositoryService {

	@Autowired
	private StudentOnboardRepositoryService studentOnboardRepositoryService;

	@Override
	public void flush() {
		

	}

	@Override
	public <S extends StudentOnboard> S saveAndFlush(S entity) {
		
		return null;
	}

	@Override
	public <S extends StudentOnboard> List<S> saveAllAndFlush(Iterable<S> entities) {
		
		return null;
	}

	@Override
	public void deleteAllInBatch(Iterable<StudentOnboard> entities) {
		

	}

	@Override
	public void deleteAllByIdInBatch(Iterable<Long> ids) {
		

	}

	@Override
	public void deleteAllInBatch() {
		

	}

	@Override
	public StudentOnboard getOne(Long id) {
		
		return null;
	}

	@SuppressWarnings("deprecation")
	@Override
	public StudentOnboard getById(Long id) {
		return studentOnboardRepositoryService.getById(id);
	}

	@Override
	public StudentOnboard getReferenceById(Long id) {
		
		return null;
	}

	@Override
	public <S extends StudentOnboard> List<S> findAll(Example<S> example) {
		
		return null;
	}

	@Override
	public <S extends StudentOnboard> List<S> findAll(Example<S> example, Sort sort) {
		
		return null;
	}

	@Override
	public <S extends StudentOnboard> List<S> saveAll(Iterable<S> entities) {
		
		return null;
	}

	@Override
	public List<StudentOnboard> findAll() {
		
		return null;
	}

	@Override
	public List<StudentOnboard> findAllById(Iterable<Long> ids) {
		
		return null;
	}

	@Override
	public <S extends StudentOnboard> S save(S entity) {
		return studentOnboardRepositoryService.save(entity);
	}

	@Override
	public Optional<StudentOnboard> findById(Long id) {
		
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
		studentOnboardRepositoryService.deleteById(id);

	}

	@Override
	public void delete(StudentOnboard entity) {
		

	}

	@Override
	public void deleteAllById(Iterable<? extends Long> ids) {
		

	}

	@Override
	public void deleteAll(Iterable<? extends StudentOnboard> entities) {
		

	}

	@Override
	public void deleteAll() {
		

	}

	@Override
	public List<StudentOnboard> findAll(Sort sort) {
		
		return null;
	}

	@Override
	public Page<StudentOnboard> findAll(Pageable pageable) {
		
		return null;
	}

	@Override
	public <S extends StudentOnboard> Optional<S> findOne(Example<S> example) {
		
		return Optional.empty();
	}

	@Override
	public <S extends StudentOnboard> Page<S> findAll(Example<S> example, Pageable pageable) {
		
		return null;
	}

	@Override
	public <S extends StudentOnboard> long count(Example<S> example) {
		
		return 0;
	}

	@Override
	public <S extends StudentOnboard> boolean exists(Example<S> example) {
		
		return false;
	}

	@Override
	public <S extends StudentOnboard, R> R findBy(Example<S> example,
			Function<FetchableFluentQuery<S>, R> queryFunction) {
		
		return null;
	}

	@Override
	public List<StudentOnboard> findAllByOrderByIdDesc() {
		return studentOnboardRepositoryService.findAllByOrderByIdDesc();
	}

	@Override
	public List<StudentOnboard> findBycustomer(Customers customers) {
		return studentOnboardRepositoryService.findBycustomer(customers);
	}

	@Override
	public void deleteBycustomer(Customers customers) {
		studentOnboardRepositoryService.deleteBycustomer(customers);
	}

	@Override
	public List<StudentOnboard> findBybatch(Batches batch) {
		return studentOnboardRepositoryService.findBybatch(batch);
	}

	@Override
	public void deleteBybatch(Batches batches) {
		studentOnboardRepositoryService.deleteBybatch(batches);
	}

	@Override
	public long countBybatch(Batches batch) {
		return studentOnboardRepositoryService.countBybatch(batch);
	}

}
