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

import com.login360.model.AppUsers;
import com.login360.model.Department;
import com.login360.repository.AppUserRepositoryService;

@Component("appUsersRepositoryImpl")
public class AppUsersRepositoryImpl implements AppUserRepositoryService {

	@Autowired
	private AppUserRepositoryService appUserRepositoryService;

	@Override
	public void flush() {
	    // You may implement this if needed or throw an exception if not required
	    throw new UnsupportedOperationException("Flush operation is not supported.");
	}

	@Override
	public <S extends AppUsers> S saveAndFlush(S entity) {
	    // Delegate to appUserRepositoryService or handle as needed
	    return appUserRepositoryService.saveAndFlush(entity);
	}

	@Override
	public <S extends AppUsers> List<S> saveAllAndFlush(Iterable<S> entities) {
	    // Delegate or return empty list
	    return appUserRepositoryService.saveAllAndFlush(entities);
	}

	@Override
	public void deleteAllInBatch(Iterable<AppUsers> entities) {
	    // Optionally implement or delegate the operation
	    throw new UnsupportedOperationException("deleteAllInBatch is not supported.");
	}

	@Override
	public void deleteAllByIdInBatch(Iterable<Long> ids) {
	    // Optionally implement or delegate the operation
	    throw new UnsupportedOperationException("deleteAllByIdInBatch is not supported.");
	}

	@Override
	public void deleteAllInBatch() {
	    // Optionally implement or delegate the operation
	    throw new UnsupportedOperationException("deleteAllInBatch is not supported.");
	}

	@Override
	public AppUsers getOne(Long id) {
	    // Return the entity or throw exception
	    return appUserRepositoryService.getOne(id);
	}

	@Override
	public AppUsers getById(Long id) {
	    // Return the entity or throw exception
	    return appUserRepositoryService.getById(id);
	}

	@Override
	public AppUsers getReferenceById(Long id) {
	    // Return the entity or throw exception
	    return appUserRepositoryService.getReferenceById(id);
	}

	@Override
	public <S extends AppUsers> List<S> findAll(Example<S> example) {
	    // Delegate or return an empty list
	    return appUserRepositoryService.findAll(example);
	}

	@Override
	public <S extends AppUsers> List<S> findAll(Example<S> example, Sort sort) {
	    // Delegate or return null
	    return appUserRepositoryService.findAll(example, sort);
	}

	@Override
	public <S extends AppUsers> List<S> saveAll(Iterable<S> entities) {
	    // Delegate or return an empty list
	    return appUserRepositoryService.saveAll(entities);
	}

	@Override
	public List<AppUsers> findAll() {
	    // Return all users
	    return appUserRepositoryService.findAll();
	}

	@Override
	public List<AppUsers> findAllById(Iterable<Long> ids) {
	    // Delegate or return an empty list
	    return appUserRepositoryService.findAllById(ids);
	}

	@Override
	public <S extends AppUsers> S save(S entity) {
	    // Save the entity and return it
	    return appUserRepositoryService.save(entity);
	}

	@Override
	public Optional<AppUsers> findById(Long id) {
	    // Find by ID or return empty
	    return appUserRepositoryService.findById(id);
	}

	@Override
	public boolean existsById(Long id) {
	    // Check if the entity exists
	    return appUserRepositoryService.existsById(id);
	}

	@Override
	public long count() {
	    // Return count (if required)
	    return appUserRepositoryService.count();
	}

	@Override
	public void deleteById(Long id) {
	    // Delegate delete operation
	    appUserRepositoryService.deleteById(id);
	}

	@Override
	public void delete(AppUsers entity) {
	    // Optionally implement or delegate delete operation
	    throw new UnsupportedOperationException("delete is not supported.");
	}

	@Override
	public void deleteAllById(Iterable<? extends Long> ids) {
	    // Optionally implement or delegate delete operation
	    throw new UnsupportedOperationException("deleteAllById is not supported.");
	}

	@Override
	public void deleteAll(Iterable<? extends AppUsers> entities) {
	    // Optionally implement or delegate delete operation
	    throw new UnsupportedOperationException("deleteAll is not supported.");
	}

	@Override
	public void deleteAll() {
	    // Optionally implement or delegate delete operation
	    throw new UnsupportedOperationException("deleteAll is not supported.");
	}

	@Override
	public List<AppUsers> findAll(Sort sort) {
	    // Implement or delegate
	    return appUserRepositoryService.findAll(sort);
	}

	@Override
	public Page<AppUsers> findAll(Pageable pageable) {
	    // Delegate to the repository or return null
	    return appUserRepositoryService.findAll(pageable);
	}

	@Override
	public <S extends AppUsers> Optional<S> findOne(Example<S> example) {
	    // Delegate or return Optional.empty
	    return appUserRepositoryService.findOne(example);
	}

	@Override
	public <S extends AppUsers> Page<S> findAll(Example<S> example, Pageable pageable) {
	    // Delegate or return null
	    return appUserRepositoryService.findAll(example, pageable);
	}

	@Override
	public <S extends AppUsers> long count(Example<S> example) {
	    // Return the count or 0
	    return appUserRepositoryService.count(example);
	}

	@Override
	public <S extends AppUsers> boolean exists(Example<S> example) {
	    // Return boolean value or false
	    return appUserRepositoryService.exists(example);
	}

	@Override
	public <S extends AppUsers, R> R findBy(Example<S> example, Function<FetchableFluentQuery<S>, R> queryFunction) {
	    // Implement or delegate
	    return appUserRepositoryService.findBy(example, queryFunction);
	}

	@Override
	public AppUsers findByemailAndPassword(String email, String password) {
	    return appUserRepositoryService.findByemailAndPassword(email, password);
	}

	@Override
	public Optional<AppUsers> findByemail(String email) {
	    return appUserRepositoryService.findByemail(email);
	}

	@Override
	public Optional<AppUsers> findByuserName(String userName) {
	    return appUserRepositoryService.findByuserName(userName);
	}

	@Override
	public AppUsers findByuid(String uid) {
	    return appUserRepositoryService.findByuid(uid);
	}

	@Override
	public AppUsers findByid(long id) {
	    return appUserRepositoryService.findByid(id);
	}

	@Override
	public List<AppUsers> findAllByOrderByIdDesc() {
		System.out.println("findAllByOrderById");
	    return appUserRepositoryService.findAllByOrderByIdDesc();
	}

	@Override
	public List<AppUsers> findByactive(boolean b) {
	    return appUserRepositoryService.findByactive(b);
	}

	@Override
	public List<AppUsers> findByactiveAndDepartment(boolean b, Department department) {
	    return appUserRepositoryService.findByactiveAndDepartment(b, department);
	}

}
