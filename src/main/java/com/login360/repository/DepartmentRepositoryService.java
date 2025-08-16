package com.login360.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.login360.model.Department;

@Repository
public interface DepartmentRepositoryService extends JpaRepository<Department, Long> {

	Optional<Department> findByCode(String deptCode);

	List<Department> findAllByActive(boolean b);

	List<Department> findAllByOrderByIdDesc();


}
