package com.login360.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.login360.model.Email;
@Repository
public interface EmailRepositoryService extends JpaRepository<Email, Long>{

}
