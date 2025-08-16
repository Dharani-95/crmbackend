package com.login360.dao;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.repository.query.FluentQuery.FetchableFluentQuery;
import org.springframework.stereotype.Component;

import com.login360.model.StudentAttendance;
import com.login360.model.StudentAttendanceInfo;
import com.login360.model.StudentOnboard;
import com.login360.repository.StudentAttendanceRepositoryService;

@Component
public class StudentAttendanceRepositoryImpl implements StudentAttendanceRepositoryService {

	@Autowired
	private StudentAttendanceRepositoryService studentAttendanceRepositoryService;

	@Override
	public void flush() {
		

	}

	@Override
	public <S extends StudentAttendance> S saveAndFlush(S entity) {
		
		return null;
	}

	@Override
	public <S extends StudentAttendance> List<S> saveAllAndFlush(Iterable<S> entities) {
		
		return null;
	}

	@Override
	public void deleteAllInBatch(Iterable<StudentAttendance> entities) {
		

	}

	@Override
	public void deleteAllByIdInBatch(Iterable<Long> ids) {
		

	}

	@Override
	public void deleteAllInBatch() {
		

	}

	@Override
	public StudentAttendance getOne(Long id) {
		
		return null;
	}

	@Override
	public StudentAttendance getById(Long id) {
		
		return null;
	}

	@Override
	public StudentAttendance getReferenceById(Long id) {
		
		return null;
	}

	@Override
	public <S extends StudentAttendance> List<S> findAll(Example<S> example) {
		
		return null;
	}

	@Override
	public <S extends StudentAttendance> List<S> findAll(Example<S> example, Sort sort) {
		
		return null;
	}

	@Override
	public <S extends StudentAttendance> List<S> saveAll(Iterable<S> entities) {
		
		return null;
	}

	@Override
	public List<StudentAttendance> findAll() {
		
		return null;
	}

	@Override
	public List<StudentAttendance> findAllById(Iterable<Long> ids) {
		
		return null;
	}

	@Override
	public <S extends StudentAttendance> S save(S entity) {
		
		return studentAttendanceRepositoryService.save(entity);
	}

	@Override
	public Optional<StudentAttendance> findById(Long id) {
		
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
	public void delete(StudentAttendance entity) {
		

	}

	@Override
	public void deleteAllById(Iterable<? extends Long> ids) {
		

	}

	@Override
	public void deleteAll(Iterable<? extends StudentAttendance> entities) {
		

	}

	@Override
	public void deleteAll() {
		

	}

	@Override
	public List<StudentAttendance> findAll(Sort sort) {
		
		return null;
	}

	@Override
	public Page<StudentAttendance> findAll(Pageable pageable) {
		
		return null;
	}

	@Override
	public <S extends StudentAttendance> Optional<S> findOne(Example<S> example) {
		
		return Optional.empty();
	}

	@Override
	public <S extends StudentAttendance> Page<S> findAll(Example<S> example, Pageable pageable) {
		
		return null;
	}

	@Override
	public <S extends StudentAttendance> long count(Example<S> example) {
		
		return 0;
	}

	@Override
	public <S extends StudentAttendance> boolean exists(Example<S> example) {
		
		return false;
	}

	@Override
	public <S extends StudentAttendance, R> R findBy(Example<S> example,
			Function<FetchableFluentQuery<S>, R> queryFunction) {
		
		return null;
	}

	@Override
	public List<StudentAttendance> findBystudentAttendanceInfo(StudentAttendanceInfo studentAttendanceInfo) {
		return studentAttendanceRepositoryService.findBystudentAttendanceInfo(studentAttendanceInfo);
	}

	@Override
	public long countBystudentAttendanceInfoAndAttendance(StudentAttendanceInfo studentAttendanceInfo,
			boolean attendance) {
		return studentAttendanceRepositoryService.countBystudentAttendanceInfoAndAttendance(studentAttendanceInfo,
				attendance);
	}

	@Override
	public List<StudentAttendance> findBystudentOnboard(StudentOnboard studentOnboard) {
		return studentAttendanceRepositoryService.findBystudentOnboard(studentOnboard);
	}

	@Override
	public void deleteBystudentOnboard(StudentOnboard studentOnboard) {
		studentAttendanceRepositoryService.deleteBystudentOnboard(studentOnboard);
		;
	}

	@Override
	public Optional<StudentAttendance> findOne(Specification<StudentAttendance> spec) {
		
		return Optional.empty();
	}

	@Override
	public List<StudentAttendance> findAll(Specification<StudentAttendance> spec) {
		
		return studentAttendanceRepositoryService.findAll(spec);
	}

	@Override
	public Page<StudentAttendance> findAll(Specification<StudentAttendance> spec, Pageable pageable) {
		
		return null;
	}

	@Override
	public List<StudentAttendance> findAll(Specification<StudentAttendance> spec, Sort sort) {
		
		return null;
	}

	@Override
	public long count(Specification<StudentAttendance> spec) {
		
		return 0;
	}

	@Override
	public boolean exists(Specification<StudentAttendance> spec) {
		
		return false;
	}

	@Override
	public long delete(Specification<StudentAttendance> spec) {
		
		return 0;
	}

	@Override
	public <S extends StudentAttendance, R> R findBy(Specification<StudentAttendance> spec,
			Function<FetchableFluentQuery<S>, R> queryFunction) {
		
		return null;
	}

}
