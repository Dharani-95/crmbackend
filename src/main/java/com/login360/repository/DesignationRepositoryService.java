package com.login360.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.login360.model.Department;
import com.login360.model.Designation;

@Repository
public interface DesignationRepositoryService extends JpaRepository<Designation, Long> {

	List<Designation> findAllByDepartment(Department department);

	Designation findByCode(String designCode);

	List<Designation> findAllByDepartmentAndActive(Department department, boolean b);

	List<Designation> findAllByOrderByIdDesc();

}
