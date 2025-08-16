package com.login360.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import com.login360.model.Batches;
import com.login360.model.Customers;
import com.login360.model.StudentOnboard;

import jakarta.transaction.Transactional;

@Repository
public interface StudentOnboardRepositoryService extends JpaRepository<StudentOnboard, Long> {
	
	List<StudentOnboard> findAllByOrderByIdDesc();

	List<StudentOnboard> findBycustomer(Customers customers);

	@Transactional
	@Modifying
	void deleteBycustomer(Customers customers);

	List<StudentOnboard> findBybatch(Batches batch);

	@Transactional
	@Modifying
	void deleteBybatch(Batches batches);

	long countBybatch(Batches batch);

}
