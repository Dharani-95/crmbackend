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

import com.login360.model.ProjectInformation;
import com.login360.repository.ProjectInformationRepositoryService;

@Component
public class ProjectInformationRepositoryImpl implements ProjectInformationRepositoryService {

	@Autowired
	private ProjectInformationRepositoryService projectInformationRepositoryService;

	@Override
	public void flush() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public <S extends ProjectInformation> S saveAndFlush(S entity) {
		return null;
	}

	@Override
	public <S extends ProjectInformation> List<S> saveAllAndFlush(Iterable<S> entities) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteAllInBatch(Iterable<ProjectInformation> entities) {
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
	public ProjectInformation getOne(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ProjectInformation getById(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ProjectInformation getReferenceById(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public <S extends ProjectInformation> List<S> findAll(Example<S> example) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public <S extends ProjectInformation> List<S> findAll(Example<S> example, Sort sort) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public @NonNull <S extends ProjectInformation> List<S> saveAll(@NonNull Iterable<S> entities) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ProjectInformation> findAll() {
		return projectInformationRepositoryService.findAll();
	}

	@Override
	public List<ProjectInformation> findAllById(@NonNull Iterable<Long> ids) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public @NonNull <S extends ProjectInformation> S save(@NonNull S entity) {
		return projectInformationRepositoryService.save(entity);
	}

	@Override
	public Optional<ProjectInformation> findById(@NonNull Long id) {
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
		projectInformationRepositoryService.deleteById(id);
	}

	@Override
	public void delete(ProjectInformation entity) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteAllById(Iterable<? extends Long> ids) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteAll(Iterable<? extends ProjectInformation> entities) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteAll() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<ProjectInformation> findAll(Sort sort) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Page<ProjectInformation> findAll(Pageable pageable) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public <S extends ProjectInformation> Optional<S> findOne(Example<S> example) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public <S extends ProjectInformation> Page<S> findAll(Example<S> example, Pageable pageable) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public <S extends ProjectInformation> long count(Example<S> example) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public <S extends ProjectInformation> boolean exists(Example<S> example) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public <S extends ProjectInformation, R> R findBy(Example<S> example,
			Function<FetchableFluentQuery<S>, R> queryFunction) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ProjectInformation> findByStudentOnboardId(Long studentId) {
		// TODO Auto-generated method stub
		return projectInformationRepositoryService.findByStudentOnboardId(studentId);
	}

}
