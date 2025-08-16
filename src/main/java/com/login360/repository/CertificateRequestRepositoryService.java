package com.login360.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.login360.model.CertificateRequest;

@Repository
public interface CertificateRequestRepositoryService extends JpaRepository<CertificateRequest, Long>  {

	List<CertificateRequest> findByStatusOrderByRequestDateDesc(String status);

}
