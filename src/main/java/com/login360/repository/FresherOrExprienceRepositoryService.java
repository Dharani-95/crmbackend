package com.login360.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.login360.model.FresherOrExprience;

@Repository
public interface FresherOrExprienceRepositoryService extends JpaRepository<FresherOrExprience, Long> {

	List<FresherOrExprience> findAllByOrderByIdDesc();

	List<FresherOrExprience> findAllByActive(boolean b);

	FresherOrExprience findByCode(String code);

}
