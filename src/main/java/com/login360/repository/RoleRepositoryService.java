package com.login360.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.login360.model.Role;

@Repository
public interface RoleRepositoryService extends JpaRepository<Role, Long> {

	Role findBycode(String roleCode);

	List<Role> findAllByActive(boolean b);

	List<Role> findAllByOrderByIdDesc();

}
