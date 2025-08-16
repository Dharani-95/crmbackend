package com.login360.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.login360.model.Customers;
import com.login360.model.Remainder;

import jakarta.transaction.Transactional;

@Repository
public interface RemainderRepositoryService extends JpaRepository<Remainder, Long> {

	List<Remainder> findByrDate(String rDate);

	List<Remainder> findAllByOrderByIdAsc();

	List<Remainder> findByrDateAndStatus(String date, String string);

	Remainder findByrDateAndCustomer(String date, Customers customers);

	@Transactional
	@Modifying
	void deleteBycustomer(Customers customers);

	Remainder findBycustomer(Customers customer);

	@Query("SELECT r FROM Remainder r WHERE (r.rDate = :currentDate OR r.status = :pendingStatus) AND r.status = :pendingStatus ORDER BY r.status DESC, r.rDate DESC")
	List<Remainder> findByrDateOrStatus(@Param("currentDate") String currentDate, @Param("pendingStatus") String pendingStatus);

}
