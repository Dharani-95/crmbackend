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

import com.login360.model.Customers;
import com.login360.model.Remainder;
import com.login360.repository.RemainderRepositoryService;

@Component
public class RemainderRepositoryImpl implements RemainderRepositoryService {

	@Autowired
	private RemainderRepositoryService remainderRepositoryService;

	@Override
	public void flush() {

	}

	@Override
	public <S extends Remainder> S saveAndFlush(S entity) {

		return null;
	}

	@Override
	public <S extends Remainder> List<S> saveAllAndFlush(Iterable<S> entities) {

		return null;
	}

	@Override
	public void deleteAllInBatch(Iterable<Remainder> entities) {

	}

	@Override
	public void deleteAllByIdInBatch(Iterable<Long> ids) {

	}

	@Override
	public void deleteAllInBatch() {

	}

	@Override
	public Remainder getOne(Long id) {

		return null;
	}

	@Override
	public Remainder getById(Long id) {

		return null;
	}

	@Override
	public Remainder getReferenceById(Long id) {

		return null;
	}

	@Override
	public <S extends Remainder> List<S> findAll(Example<S> example) {

		return null;
	}

	@Override
	public <S extends Remainder> List<S> findAll(Example<S> example, Sort sort) {

		return null;
	}

	@Override
	public <S extends Remainder> List<S> saveAll(Iterable<S> entities) {

		return null;
	}

	@Override
	public List<Remainder> findAll() {

		return null;
	}

	@Override
	public List<Remainder> findAllById(Iterable<Long> ids) {

		return null;
	}

	@Override
	public <S extends Remainder> S save(S entity) {

		return remainderRepositoryService.save(entity);
	}

	@Override
	public @NonNull Optional<Remainder> findById(@NonNull Long id) {

		return remainderRepositoryService.findById(id);
	}

	@Override
	public boolean existsById(@NonNull Long id) {

		return false;
	}

	@Override
	public long count() {

		return 0;
	}

	@Override
	public void deleteById(Long id) {

		remainderRepositoryService.deleteById(id);
	}

	@Override
	public void delete(Remainder entity) {

	}

	@Override
	public void deleteAllById(Iterable<? extends Long> ids) {

	}

	@Override
	public void deleteAll(Iterable<? extends Remainder> entities) {

	}

	@Override
	public void deleteAll() {

	}

	@Override
	public List<Remainder> findAll(Sort sort) {

		return null;
	}

	@Override
	public Page<Remainder> findAll(Pageable pageable) {

		return null;
	}

	@Override
	public <S extends Remainder> Optional<S> findOne(Example<S> example) {

		return Optional.empty();
	}

	@Override
	public <S extends Remainder> Page<S> findAll(Example<S> example, Pageable pageable) {

		return null;
	}

	@Override
	public <S extends Remainder> long count(Example<S> example) {

		return 0;
	}

	@Override
	public <S extends Remainder> boolean exists(Example<S> example) {

		return false;
	}

	@Override
	public <S extends Remainder, R> R findBy(Example<S> example, Function<FetchableFluentQuery<S>, R> queryFunction) {

		return null;
	}

	@Override
	public List<Remainder> findByrDate(String rDate) {

		return remainderRepositoryService.findByrDate(rDate);
	}

	@Override
	public List<Remainder> findAllByOrderByIdAsc() {
		return remainderRepositoryService.findAllByOrderByIdAsc();
	}

	@Override
	public List<Remainder> findByrDateAndStatus(String date, String string) {
		return remainderRepositoryService.findByrDateAndStatus(date, string);
	}

	@Override
	public void deleteBycustomer(Customers customers) {
		remainderRepositoryService.deleteBycustomer(customers);

	}

	@Override
	public Remainder findBycustomer(Customers customer) {
		return remainderRepositoryService.findBycustomer(customer);
	}

	@Override
	public Remainder findByrDateAndCustomer(String date, Customers customers) {
		return remainderRepositoryService.findByrDateAndCustomer(date, customers);
	}

	@Override
	public List<Remainder> findByrDateOrStatus(String date, String pending) {
		return remainderRepositoryService.findByrDateOrStatus(date, pending);
	}

}
