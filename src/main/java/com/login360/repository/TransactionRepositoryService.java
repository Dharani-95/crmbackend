package com.login360.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.login360.model.Customers;
import com.login360.model.Transaction;

@Repository
public interface TransactionRepositoryService
		extends JpaRepository<Transaction, Long>, JpaSpecificationExecutor<Transaction> {

	List<Transaction> findAllBycustomer(Customers customers);

	List<Transaction> findBytDate(String date1);

	@Query(value = "SELECT * FROM login360.transaction where TO_TIMESTAMP(t_date, 'YYYY-Mon-DD')"
			+ "  between CAST(?1 AS timestamp with time zone)"
			+ " and CAST(?2 AS timestamp with time zone)  order by t_date DESC",nativeQuery = true)
	List<Transaction> findBytDateBetween(String fromDate, String toDate);

	void deleteBycustomer(Customers customers);

}
