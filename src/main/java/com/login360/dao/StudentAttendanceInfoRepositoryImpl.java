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
import com.login360.model.StudentAttendanceInfo;
import com.login360.repository.StudentAttendanceInfoRepositoryService;

@Component
public class StudentAttendanceInfoRepositoryImpl implements StudentAttendanceInfoRepositoryService {

	@Autowired
	private StudentAttendanceInfoRepositoryService studentAttendanceInfoRepositoryService;

	@Override
	public void flush() {
		

	}

	@Override
	public <S extends StudentAttendanceInfo> S saveAndFlush(S entity) {
		
		return null;
	}

	@Override
	public <S extends StudentAttendanceInfo> List<S> saveAllAndFlush(Iterable<S> entities) {
		
		return null;
	}

	@Override
	public void deleteAllInBatch(Iterable<StudentAttendanceInfo> entities) {
		

	}

	@Override
	public void deleteAllByIdInBatch(Iterable<Long> ids) {
		

	}

	@Override
	public void deleteAllInBatch() {
		

	}

	@Override
	public StudentAttendanceInfo getOne(Long id) {
		
		return null;
	}

	@Override
	public StudentAttendanceInfo getById(Long id) {
		
		return null;
	}

	@Override
	public StudentAttendanceInfo getReferenceById(Long id) {
		
		return null;
	}

	@Override
	public <S extends StudentAttendanceInfo> List<S> findAll(Example<S> example) {
		
		return null;
	}

	@Override
	public <S extends StudentAttendanceInfo> List<S> findAll(Example<S> example, Sort sort) {
		
		return null;
	}

	@Override
	public <S extends StudentAttendanceInfo> List<S> saveAll(Iterable<S> entities) {
		
		return null;
	}

	@Override
	public List<StudentAttendanceInfo> findAll() {
		
		return null;
	}

	@Override
	public List<StudentAttendanceInfo> findAllById(Iterable<Long> ids) {
		
		return null;
	}

	@Override
	public <S extends StudentAttendanceInfo> S save(S entity) {
		
		return studentAttendanceInfoRepositoryService.save(entity);
	}

	@Override
	public Optional<StudentAttendanceInfo> findById(Long id) {
		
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
	public void delete(StudentAttendanceInfo entity) {
		

	}

	@Override
	public void deleteAllById(Iterable<? extends Long> ids) {
		

	}

	@Override
	public void deleteAll(Iterable<? extends StudentAttendanceInfo> entities) {
		

	}

	@Override
	public void deleteAll() {
		

	}

	@Override
	public List<StudentAttendanceInfo> findAll(Sort sort) {
		
		return null;
	}

	@Override
	public Page<StudentAttendanceInfo> findAll(Pageable pageable) {
		
		return null;
	}

	@Override
	public <S extends StudentAttendanceInfo> Optional<S> findOne(Example<S> example) {
		
		return Optional.empty();
	}

	@Override
	public <S extends StudentAttendanceInfo> Page<S> findAll(Example<S> example, Pageable pageable) {
		
		return null;
	}

	@Override
	public <S extends StudentAttendanceInfo> long count(Example<S> example) {
		
		return 0;
	}

	@Override
	public <S extends StudentAttendanceInfo> boolean exists(Example<S> example) {
		
		return false;
	}

	@Override
	public <S extends StudentAttendanceInfo, R> R findBy(Example<S> example,
			Function<FetchableFluentQuery<S>, R> queryFunction) {
		
		return null;
	}

	@Override
	public StudentAttendanceInfo findBybatchAndAttDate(Batches batch, String attDate) {
		return studentAttendanceInfoRepositoryService.findBybatchAndAttDate(batch, attDate);
	}

	@Override
	public List<StudentAttendanceInfo> findBybatch(Batches batch) {
		return studentAttendanceInfoRepositoryService.findBybatch(batch);
	}

	@Override
	public List<StudentAttendanceInfo> findBybatchAndStatus(Batches batches, String completed) {
		
		return studentAttendanceInfoRepositoryService.findBybatchAndStatus(batches, completed);
	}

	@Override
    public int countBybatch(Batches batch) {
       return studentAttendanceInfoRepositoryService.countBybatch(batch);
    }

}
