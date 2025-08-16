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

import com.login360.model.Customers;
import com.login360.model.Transaction;
import com.login360.repository.TransactionRepositoryService;

@Component
public class TransactionRepositoryImpl implements TransactionRepositoryService {

	@Autowired
	private TransactionRepositoryService transactionRepositoryService;

	@Override
	public void flush() {
	}

	@Override
	public <S extends Transaction> S saveAndFlush(S entity) {
		return null;
	}

	@Override
	public <S extends Transaction> List<S> saveAllAndFlush(Iterable<S> entities) {
		return null;
	}

	@Override
	public void deleteAllInBatch(Iterable<Transaction> entities) {
	}

	@Override
	public void deleteAllByIdInBatch(Iterable<Long> ids) {
	}

	@Override
	public void deleteAllInBatch() {
	}

	@Override
	public Transaction getOne(Long id) {
		return null;
	}

	@Override
	public Transaction getById(Long id) {
		return null;
	}

	@Override
	public Transaction getReferenceById(Long id) {
		return null;
	}

	@Override
	public <S extends Transaction> List<S> findAll(Example<S> example) {
		return null;
	}

	@Override
	public <S extends Transaction> List<S> findAll(Example<S> example, Sort sort) {
		return null;
	}

	@Override
	public <S extends Transaction> List<S> saveAll(Iterable<S> entities) {
		return null;
	}

	@Override
	public List<Transaction> findAll() {
		return transactionRepositoryService.findAll();
	}

	@Override
	public List<Transaction> findAllById(Iterable<Long> ids) {
		return null;
	}

	@Override
	public <S extends Transaction> S save(S entity) {
		return transactionRepositoryService.save(entity);
	}

	@Override
	public Optional<Transaction> findById(Long id) {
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
		transactionRepositoryService.deleteById(id);
	}

	@Override
	public void delete(Transaction entity) {
	}

	@Override
	public void deleteAllById(Iterable<? extends Long> ids) {
	}

	@Override
	public void deleteAll(Iterable<? extends Transaction> entities) {
	}

	@Override
	public void deleteAll() {
	}

	@Override
	public List<Transaction> findAll(Sort sort) {
		return null;
	}

	@Override
	public Page<Transaction> findAll(Pageable pageable) {
		return null;
	}

	@Override
	public <S extends Transaction> Optional<S> findOne(Example<S> example) {
		return Optional.empty();
	}

	@Override
	public <S extends Transaction> Page<S> findAll(Example<S> example, Pageable pageable) {
		return null;
	}

	@Override
	public <S extends Transaction> long count(Example<S> example) {
		return 0;
	}

	@Override
	public <S extends Transaction> boolean exists(Example<S> example) {
		return false;
	}

	@Override
	public <S extends Transaction, R> R findBy(Example<S> example, Function<FetchableFluentQuery<S>, R> queryFunction) {
		return null;
	}

	@Override
	public List<Transaction> findAllBycustomer(Customers customers) {
		return transactionRepositoryService.findAllBycustomer(customers);
	}

	@Override
	public List<Transaction> findBytDate(String date1) {
		return transactionRepositoryService.findBytDate(date1);
	}

	@Override
	public List<Transaction> findBytDateBetween(String fromDate, String toDate) {
		return transactionRepositoryService.findBytDateBetween(fromDate, toDate);
	}

	@Override
	public Optional<Transaction> findOne(Specification<Transaction> spec) {
		return Optional.empty();
	}

	@Override
	public List<Transaction> findAll(Specification<Transaction> spec) {
		return transactionRepositoryService.findAll(spec);
	}

	@Override
	public Page<Transaction> findAll(Specification<Transaction> spec, Pageable pageable) {
		return null;
	}

	@Override
	public List<Transaction> findAll(Specification<Transaction> spec, Sort sort) {
		return null;
	}

	@Override
	public long count(Specification<Transaction> spec) {
		return 0;
	}

	@Override
	public boolean exists(Specification<Transaction> spec) {
		return false;
	}

	@Override
	public long delete(Specification<Transaction> spec) {
		return 0;
	}

	@Override
	public <S extends Transaction, R> R findBy(Specification<Transaction> spec,
			Function<FetchableFluentQuery<S>, R> queryFunction) {
		return null;
	}

	@Override
	public void deleteBycustomer(Customers customers) {
		transactionRepositoryService.deleteBycustomer(customers);
	}

}
