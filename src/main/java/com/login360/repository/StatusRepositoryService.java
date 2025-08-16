package com.login360.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.login360.model.Status;

@Repository
public interface StatusRepositoryService  extends JpaRepository<Status, Long>{

	List<Status> findAllByActive(boolean b);

	List<Status> findAllByOrderByIdDesc();

	List<Status> findAllByActiveOrderBySeriesAsc(boolean b);

	Status findByCode(String statusCode);

}
