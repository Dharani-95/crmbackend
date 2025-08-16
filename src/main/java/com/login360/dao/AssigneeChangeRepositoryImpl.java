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

import com.login360.model.AppUsers;
import com.login360.model.AssigneeChange;
import com.login360.repository.AssigneeChangeRepositoryService;

@Component
public class AssigneeChangeRepositoryImpl implements AssigneeChangeRepositoryService {

	@Autowired
	AssigneeChangeRepositoryService assigneeChangeRepositoryService;

	@Override
	public void flush() {
		throw new UnsupportedOperationException("notImplemented() cannot be performed because ...");
	}

	@Override
	public <S extends AssigneeChange> S saveAndFlush(S entity) {

		return null;
	}

	@Override
	public <S extends AssigneeChange> List<S> saveAllAndFlush(Iterable<S> entities) {

		return Collections.emptyList();
	}

	@Override
	public void deleteAllInBatch(Iterable<AssigneeChange> entities) {
		throw new UnsupportedOperationException("notImplemented() cannot be performed because ...");
	}

	@Override
	public void deleteAllByIdInBatch(Iterable<Long> ids) {
		throw new UnsupportedOperationException("notImplemented() cannot be performed because ...");
	}

	@Override
	public void deleteAllInBatch() {
		throw new UnsupportedOperationException("notImplemented() cannot be performed because ...");
	}

	@Override
	public AssigneeChange getOne(Long id) {

		return null;
	}

	@Override
	public AssigneeChange getById(Long id) {

		return null;
	}

	@Override
	public AssigneeChange getReferenceById(Long id) {

		return null;
	}

	@Override
	public <S extends AssigneeChange> List<S> findAll(Example<S> example) {

		return null;
	}

	@Override
	public <S extends AssigneeChange> List<S> findAll(Example<S> example, Sort sort) {

		return null;
	}

	@Override
	public <S extends AssigneeChange> List<S> saveAll(Iterable<S> entities) {

		return null;
	}

	@Override
	public List<AssigneeChange> findAll() {

		return assigneeChangeRepositoryService.findAll();
	}

	@Override
	public List<AssigneeChange> findAllById(Iterable<Long> ids) {

		return Collections.emptyList();
	}

	@Override
	public <S extends AssigneeChange> S save(S entity) {

		return assigneeChangeRepositoryService.save(entity);
	}

	@Override
	public Optional<AssigneeChange> findById(Long id) {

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
		assigneeChangeRepositoryService.deleteById(id);
	}

	@Override
	public void delete(AssigneeChange entity) {
		throw new UnsupportedOperationException("notImplemented() cannot be performed because ...");
	}

	@Override
	public void deleteAllById(Iterable<? extends Long> ids) {
		throw new UnsupportedOperationException("notImplemented() cannot be performed because ...");
	}

	@Override
	public void deleteAll(Iterable<? extends AssigneeChange> entities) {
		throw new UnsupportedOperationException("notImplemented() cannot be performed because ...");
	}

	@Override
	public void deleteAll() {
		throw new UnsupportedOperationException("notImplemented() cannot be performed because ...");
	}

	@Override
	public List<AssigneeChange> findAll(Sort sort) {

		return Collections.emptyList();
	}

	@Override
	public Page<AssigneeChange> findAll(Pageable pageable) {

		return null;
	}

	@Override
	public <S extends AssigneeChange> Optional<S> findOne(Example<S> example) {

		return Optional.empty();
	}

	@Override
	public <S extends AssigneeChange> Page<S> findAll(Example<S> example, Pageable pageable) {

		return null;
	}

	@Override
	public <S extends AssigneeChange> long count(Example<S> example) {

		return 0;
	}

	@Override
	public <S extends AssigneeChange> boolean exists(Example<S> example) {

		return false;
	}

	@Override
	public <S extends AssigneeChange, R> R findBy(Example<S> example,
			Function<FetchableFluentQuery<S>, R> queryFunction) {

		return null;
	}

	@Override
	public AssigneeChange findByassigneeToAndAssignDate(AppUsers appUsers, String date) {
		return assigneeChangeRepositoryService.findByassigneeToAndAssignDate(appUsers, date);
	}

}
