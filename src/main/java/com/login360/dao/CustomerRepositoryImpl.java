package com.login360.dao;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.repository.query.FluentQuery.FetchableFluentQuery;
import org.springframework.stereotype.Component;

import com.login360.model.AppUsers;
import com.login360.model.Courses;
import com.login360.model.Customers;
import com.login360.model.Status;
import com.login360.repository.CustomerRepositoryService;

@Component
public class CustomerRepositoryImpl implements CustomerRepositoryService {

	@Autowired
	private CustomerRepositoryService customerRepositoryService;

	@Override
	public void flush() {

	}

	@Override
	public <S extends Customers> S saveAndFlush(S entity) {

		return null;
	}

	@Override
	public <S extends Customers> List<S> saveAllAndFlush(Iterable<S> entities) {

		return null;
	}

	@Override
	public void deleteAllInBatch(Iterable<Customers> entities) {

	}

	@Override
	public void deleteAllByIdInBatch(Iterable<Long> ids) {

	}

	@Override
	public void deleteAllInBatch() {

	}

	@Override
	public Customers getOne(Long id) {

		return null;
	}

	@Override
	public Customers getById(Long id) {

		return null;
	}

	@Override
	public Customers getReferenceById(Long id) {

		return null;
	}

	@Override
	public <S extends Customers> List<S> findAll(Example<S> example) {

		return null;
	}

	@Override
	public <S extends Customers> List<S> findAll(Example<S> example, Sort sort) {

		return null;
	}

	@Override
	public <S extends Customers> List<S> saveAll(Iterable<S> entities) {

		return null;
	}

	@Override
	public List<Customers> findAll() {
		return customerRepositoryService.findAll();
	}

	@Override
	public List<Customers> findAllById(Iterable<Long> ids) {

		return null;
	}

	@Override
	public <S extends Customers> S save(S entity) {
		return customerRepositoryService.save(entity);
	}

	@Override
	public Optional<Customers> findById(Long id) {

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
	public void delete(Customers entity) {

	}

	@Override
	public void deleteAllById(Iterable<? extends Long> ids) {

	}

	@Override
	public void deleteAll(Iterable<? extends Customers> entities) {

	}

	@Override
	public void deleteAll() {

	}

	@Override
	public List<Customers> findAll(Sort sort) {

		return null;
	}

	@Override
	public Page<Customers> findAll(Pageable pageable) {

		return null;
	}

	@Override
	public <S extends Customers> Optional<S> findOne(Example<S> example) {

		return Optional.empty();
	}

	@Override
	public <S extends Customers> Page<S> findAll(Example<S> example, Pageable pageable) {

		return null;
	}

	@Override
	public <S extends Customers> long count(Example<S> example) {

		return 0;
	}

	@Override
	public <S extends Customers> boolean exists(Example<S> example) {

		return false;
	}

	@Override
	public <S extends Customers, R> R findBy(Example<S> example, Function<FetchableFluentQuery<S>, R> queryFunction) {

		return null;
	}

	@Override
	public Customers findByid(long id) {
		return customerRepositoryService.findByid(id);
	}

	@Override
	public Stream<Customers> findAllBystatus(Status statusCode) {
		return customerRepositoryService.findAllBystatus(statusCode);
	}

	@Override
	public Customers findBycid(String cid) {
		return customerRepositoryService.findBycid(cid);
	}

	@Override
	public List<Customers> findByEnquiryDate(String date) {
		return customerRepositoryService.findByEnquiryDate(date);
	}

	@Override
	public List<Customers> findAllBycourse(Courses course) {
		return customerRepositoryService.findAllBycourse(course);
	}

	@Override
	public void deleteBycid(String cid) {
		customerRepositoryService.deleteBycid(cid);
	}

	@Override
	public List<Customers> findTop20ByMobileNumberContainingIgnoreCaseOrNameContainingIgnoreCase(String key,
			String key2) {
		return customerRepositoryService.findTop20ByMobileNumberContainingIgnoreCaseOrNameContainingIgnoreCase(key,
				key2);
	}

	@Override
	public List<Customers> findAllBystatusAndAssignee(Status byStatusCode, AppUsers appUsers) {
		return customerRepositoryService.findAllBystatusAndAssignee(byStatusCode, appUsers);
	}

	@Override
	public Optional<Customers> findOne(Specification<Customers> spec) {

		return Optional.empty();
	}

	@Override
	public List<Customers> findAll(Specification<Customers> spec) {
		return customerRepositoryService.findAll(spec);
	}

	@Override
	public Page<Customers> findAll(Specification<Customers> spec, Pageable pageable) {

		return null;
	}

	@Override
	public List<Customers> findAll(Specification<Customers> spec, Sort sort) {

		return null;
	}

	@Override
	public long count(Specification<Customers> spec) {

		return 0;
	}

	@Override
	public boolean exists(Specification<Customers> spec) {

		return false;
	}

	@Override
	public long delete(Specification<Customers> spec) {

		return 0;
	}

	@Override
	public <S extends Customers, R> R findBy(Specification<Customers> spec,
			Function<FetchableFluentQuery<S>, R> queryFunction) {

		return null;
	}

	@Override
	public Customers findByMobileNumber(String mobileNumber) {

		return customerRepositoryService.findByMobileNumber(mobileNumber);
	}

	@Override
	public List<Customers> findByassigneeOrAssignee(AppUsers assigneeFrom, AppUsers assigneeTo) {
		return customerRepositoryService.findByassigneeOrAssignee(assigneeFrom, assigneeTo);
	}

	@Override
	public List<Customers> findByassigneeOrAssigneeAndStatus(AppUsers assigneeFrom, AppUsers assigneeTo,
			Status status) {
		return customerRepositoryService.findByassigneeOrAssigneeAndStatus(assigneeFrom, assigneeTo, status);
	}

	@Override
	public Page<Customers> findAllByStatusAndAssigneeAndLastModifiedDate(Status status, AppUsers assignee,
			Date startDate, Date endDate, Pageable pageable) {
		return customerRepositoryService.findAllByStatusAndAssigneeAndLastModifiedDate(status, assignee, startDate,
				endDate, pageable);
	}

	@Override
	public long countByStatus(Status status) {
		return customerRepositoryService.countByStatus(status);
	}

	@Override
	public Page<Customers> findAllByStatus(Status status, Pageable pageable) {
		return customerRepositoryService.findAllByStatus(status, pageable);
	}

	@Override
	public long countByStatusAndAssignee(Status status, AppUsers appUser) {
		return customerRepositoryService.countByStatus(status);
	}

	@Override
	public Stream<Customers> findAllByStatusAndAssigneeAndLastModifiedDate(Status status, AppUsers appUser, Date date,
			Date date2) {
		return customerRepositoryService.findAllByStatusAndAssigneeAndLastModifiedDate(status, appUser, date, date2);
	}

	@Override
	public Stream<Customers> findAllByMultipleAssigneesAndDateRange(Status status, List<AppUsers> assignees,
			Date startDate, Date endDate) {
		return customerRepositoryService.findAllByMultipleAssigneesAndDateRange(status, assignees, startDate, endDate);
	}

	@Override
	public Stream<Customers> streamAllByStatusAndLastModifiedDate(Status status, Date startDate,  Date endDate) {
		return customerRepositoryService.streamAllByStatusAndLastModifiedDate(status,startDate,endDate);
	}

}
