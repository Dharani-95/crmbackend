package com.login360.dao;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery.FetchableFluentQuery;
import org.springframework.stereotype.Component;

import com.login360.model.Batches;
import com.login360.model.MockValidationInfo;
import com.login360.repository.MockValidationInfoRepositoryService;

@Component
public class MockValidationInfoRepositoryImpl implements MockValidationInfoRepositoryService {

	private final MockValidationInfoRepositoryService mockValidationInfoRepositoryService;

	public MockValidationInfoRepositoryImpl(MockValidationInfoRepositoryService mockValidationInfoRepositoryService) {
		this.mockValidationInfoRepositoryService = mockValidationInfoRepositoryService;
	}

	@Override
	public void flush() {

	}

	@Override
	public <S extends MockValidationInfo> S saveAndFlush(S entity) {

		return null;
	}

	@Override
	public <S extends MockValidationInfo> List<S> saveAllAndFlush(Iterable<S> entities) {

		return null;
	}

	@Override
	public void deleteAllInBatch(Iterable<MockValidationInfo> entities) {

	}

	@Override
	public void deleteAllByIdInBatch(Iterable<Long> ids) {

	}

	@Override
	public void deleteAllInBatch() {

	}

	@Override
	public MockValidationInfo getOne(Long id) {

		return null;
	}

	@Override
	public MockValidationInfo getById(Long id) {

		return null;
	}

	@Override
	public MockValidationInfo getReferenceById(Long id) {

		return null;
	}

	@Override
	public <S extends MockValidationInfo> List<S> findAll(Example<S> example) {

		return null;
	}

	@Override
	public <S extends MockValidationInfo> List<S> findAll(Example<S> example, Sort sort) {

		return null;
	}

	@Override
	public <S extends MockValidationInfo> List<S> saveAll(Iterable<S> entities) {

		return null;
	}

	@Override
	public List<MockValidationInfo> findAll() {

		return null;
	}

	@Override
	public List<MockValidationInfo> findAllById(Iterable<Long> ids) {

		return null;
	}

	@Override
	public <S extends MockValidationInfo> S save(S entity) {

		return mockValidationInfoRepositoryService.save(entity);
	}

	@Override
	public Optional<MockValidationInfo> findById(Long id) {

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
	public void delete(MockValidationInfo entity) {

	}

	@Override
	public void deleteAllById(Iterable<? extends Long> ids) {

	}

	@Override
	public void deleteAll(Iterable<? extends MockValidationInfo> entities) {

	}

	@Override
	public void deleteAll() {

	}

	@Override
	public List<MockValidationInfo> findAll(Sort sort) {

		return null;
	}

	@Override
	public Page<MockValidationInfo> findAll(Pageable pageable) {

		return null;
	}

	@Override
	public <S extends MockValidationInfo> Optional<S> findOne(Example<S> example) {

		return Optional.empty();
	}

	@Override
	public <S extends MockValidationInfo> Page<S> findAll(Example<S> example, Pageable pageable) {

		return null;
	}

	@Override
	public <S extends MockValidationInfo> long count(Example<S> example) {

		return 0;
	}

	@Override
	public <S extends MockValidationInfo> boolean exists(Example<S> example) {

		return false;
	}

	@Override
	public <S extends MockValidationInfo, R> R findBy(Example<S> example,
			Function<FetchableFluentQuery<S>, R> queryFunction) {

		return null;
	}

	@Override
	public List<MockValidationInfo> findByBatchOrderByValidationDateDesc(Batches batch) {
		return mockValidationInfoRepositoryService.findByBatchOrderByValidationDateDesc(batch);
	}

}
