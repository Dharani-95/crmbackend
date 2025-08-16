package com.login360.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.login360.model.AppUsers;
import com.login360.model.AssigneeChange;

@Repository
public interface AssigneeChangeRepositoryService extends JpaRepository<AssigneeChange, Long> {

	AssigneeChange findByassigneeToAndAssignDate(AppUsers appUsers, String date);


	
	

}
