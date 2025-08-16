package com.login360.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.login360.model.Batches;
import com.login360.model.ValidationInfo;

@Repository
public interface ValidationInfoRepositoryService extends JpaRepository<ValidationInfo, Long> {

	List<ValidationInfo> findByBatchOrderByValidationDateDesc(Batches batch);

}
