package com.login360.repository;

import java.util.Date;
import java.util.List;
import java.util.stream.Stream;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.login360.model.AppUsers;
import com.login360.model.Courses;
import com.login360.model.Customers;
import com.login360.model.Status;

import jakarta.transaction.Transactional;

@Repository
public interface CustomerRepositoryService extends JpaRepository<Customers, Long>, JpaSpecificationExecutor<Customers> {

	Customers findByid(long id);

	Stream<Customers> findAllBystatus(Status statusCode);

	@Query("SELECT c FROM Customers c WHERE c.status = :status AND c.lastModifiedDate BETWEEN :startDate AND :endDate")
	Stream<Customers> streamAllByStatusAndLastModifiedDate(@Param("status") Status status,
			@Param("startDate") Date startDate, @Param("endDate") Date endDate);

	Customers findBycid(String cid);

	List<Customers> findByEnquiryDate(String date);

	List<Customers> findAllBycourse(Courses course);

	@Transactional
	@Modifying
	void deleteBycid(String cid);

	List<Customers> findTop20ByMobileNumberContainingIgnoreCaseOrNameContainingIgnoreCase(String key, String key2);

	List<Customers> findAllBystatusAndAssignee(Status byStatusCode, AppUsers appUsers);

	Customers findByMobileNumber(String mobileNumber);

	List<Customers> findByassigneeOrAssignee(AppUsers assigneeFrom, AppUsers assigneeTo);

	List<Customers> findByassigneeOrAssigneeAndStatus(AppUsers assigneeFrom, AppUsers assigneeTo, Status status);

	@Query("SELECT c FROM Customers c WHERE c.status = :status AND c.assignee = :assignee AND c.lastModifiedDate BETWEEN :startDate AND :endDate")
	Page<Customers> findAllByStatusAndAssigneeAndLastModifiedDate(@Param("status") Status status,
			@Param("assignee") AppUsers assignee, @Param("startDate") Date startDate, @Param("endDate") Date endDate,
			Pageable pageable);

	long countByStatus(Status status);

	Page<Customers> findAllByStatus(Status status, Pageable pageable);

	long countByStatusAndAssignee(Status status, AppUsers appUser);

	@Query("SELECT c FROM Customers c WHERE c.status = :status AND c.assignee = :assignee AND c.lastModifiedDate BETWEEN :startDate AND :endDate")
	Stream<Customers> findAllByStatusAndAssigneeAndLastModifiedDate(@Param("status") Status status,
			@Param("assignee") AppUsers assignee, @Param("startDate") Date startDate, @Param("endDate") Date endDate);

	@Query("SELECT c FROM Customers c WHERE c.status = :status AND c.assignee IN :assignees AND c.lastModifiedDate BETWEEN :startDate AND :endDate")
	Stream<Customers> findAllByMultipleAssigneesAndDateRange(@Param("status") Status status,
			@Param("assignees") List<AppUsers> assignees, @Param("startDate") Date startDate,
			@Param("endDate") Date endDate);

}