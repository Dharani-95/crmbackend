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

import com.login360.model.AppUsers;
import com.login360.model.Batches;
import com.login360.model.Branch;
import com.login360.model.Courses;
import com.login360.repository.BatchesRepositoryService;
import java.util.Collections;

@Component
public class BatchesRepositoryImpl implements BatchesRepositoryService {

	@Autowired
	private BatchesRepositoryService batchesRepositoryService;

	@Override
	public void flush() {
		throw new UnsupportedOperationException("notImplemented() cannot be performed because ...");
	}

	@Override
	public <S extends Batches> S saveAndFlush(S entity) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public <S extends Batches> List<S> saveAllAndFlush(Iterable<S> entities) {
		// TODO Auto-generated method stub
		return Collections.emptyList();
	}

	@Override
	public void deleteAllInBatch(Iterable<Batches> entities) {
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
	public Batches getOne(Long id) {
		return null;
	}

	@SuppressWarnings("deprecation")
	@Override
	public Batches getById(Long id) {
		return batchesRepositoryService.getById(id);
	}

	@Override
	public Batches getReferenceById(Long id) {
		return null;
	}

	@Override
	public <S extends Batches> List<S> findAll(Example<S> example) {
		return null;
	}

	@Override
	public <S extends Batches> List<S> findAll(Example<S> example, Sort sort) {
		return null;
	}

	@Override
	public <S extends Batches> List<S> saveAll(Iterable<S> entities) {
		return Collections.emptyList();
	}

	@Override
	public List<Batches> findAll() {
		return batchesRepositoryService.findAll();
	}

	@Override
	public List<Batches> findAllById(Iterable<Long> ids) {
		return Collections.emptyList();
	}

	@Override
	public <S extends Batches> S save(S entity) {
		return batchesRepositoryService.save(entity);
	}

	@Override
	public Optional<Batches> findById(Long id) {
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
		batchesRepositoryService.deleteById(id);

	}

	@Override
	public void delete(Batches entity) {
		throw new UnsupportedOperationException("notImplemented() cannot be performed because ...");
	}

	@Override
	public void deleteAllById(Iterable<? extends Long> ids) {
		// TODO Auto-generated method stub

	}

	@Override
	public void deleteAll(@NonNull Iterable<? extends Batches> entities) {
		// TODO Auto-generated method stub

	}

	@Override
	public void deleteAll() {
		throw new UnsupportedOperationException("notImplemented() cannot be performed because ...");
	}

	@Override
	public List<Batches> findAll(Sort sort) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Page<Batches> findAll(Pageable pageable) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public <S extends Batches> Optional<S> findOne(Example<S> example) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public <S extends Batches> Page<S> findAll(Example<S> example, Pageable pageable) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public <S extends Batches> long count(Example<S> example) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public <S extends Batches> boolean exists(Example<S> example) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public <S extends Batches, R> R findBy(Example<S> example, Function<FetchableFluentQuery<S>, R> queryFunction) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Batches> findAllByOrderByIdDesc() {
		return batchesRepositoryService.findAllByOrderByIdDesc();
	}

	@Override
	public List<Batches> findBystatus(String status) {
		return batchesRepositoryService.findBystatus(status);
	}

	@Override
	public List<Batches> findBycourse(Courses course) {
		return batchesRepositoryService.findBycourse(course);
	}

	@Override
	public List<Batches> findBystatusAndCourse(String status, Courses course) {
		return batchesRepositoryService.findBystatusAndCourse(status, course);
	}

	@Override
	public List<Batches> findByTrainnerOrAltTrainnerOrReportingOrderByIdDesc(AppUsers appUsers, AppUsers appUsers2,
			AppUsers appUsers3) {
		return batchesRepositoryService.findByTrainnerOrAltTrainnerOrReportingOrderByIdDesc(appUsers, appUsers2,
				appUsers3);
	}

	@Override
	public List<Batches> findByCourseAndStatusNot(Courses course, String closed) {
		return batchesRepositoryService.findByCourseAndStatusNot(course, closed);
	}

	@Override
	public List<Batches> findAllByStatusNot(String closed) {
		return batchesRepositoryService.findAllByStatusNot(closed);
	}

	@Override
	public List<Batches> findAllByBranchAndStatusOrderByIdDesc(Branch branch, String status) {
		return batchesRepositoryService.findAllByBranchAndStatusOrderByIdDesc(branch, status);
	}

	@Override
	public List<Batches> findAllByStartDateContains(String nextMonth) {
		return batchesRepositoryService.findAllByStartDateContains(nextMonth);
	}

}
