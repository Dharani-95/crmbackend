package com.login360.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.login360.model.Customers;
import com.login360.model.Followup;

import jakarta.transaction.Transactional;

@Repository
public interface FollowupRepositoryService extends JpaRepository<Followup, Long> {

	List<Followup> findByCustomer(Customers customer);

	List<Followup> findByFdate(String fdate);

	@Transactional
	@Modifying
	void deleteBycustomer(Customers customers);

	List<Followup> findByfdateStartingWith(String date);

	@Query("SELECT f FROM Followup f WHERE f.customer = :customer ORDER BY f.id DESC LIMIT 1")
	Followup getCustomerLastFollowup(@Param("customer") Customers customer);
}
