package com.login360.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.login360.model.Leads;

@Repository
public interface LeadsRepositoryService extends JpaRepository<Leads, Long> {

	List<Leads> findAllByActive(boolean b);

	List<Leads> findAllByOrderByIdDesc();

	Leads findByCode(String code);

	

}
