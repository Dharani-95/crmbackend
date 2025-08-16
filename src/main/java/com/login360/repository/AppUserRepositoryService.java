package com.login360.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.login360.model.AppUsers;
import com.login360.model.Department;

@Repository
public interface AppUserRepositoryService extends JpaRepository<AppUsers,Long> {

	AppUsers findByemailAndPassword(String email, String password);

	Optional<AppUsers> findByemail(String email);
	
	Optional<AppUsers> findByuserName(String userName);

	AppUsers findByuid(String uid);

	AppUsers findByid(long id);

	List<AppUsers> findAllByOrderByIdDesc();

	List<AppUsers> findByactive(boolean b);

	List<AppUsers> findByactiveAndDepartment(boolean b, Department department);

}
