package com.login360.model;

import com.login360.audit.Auditable;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "customers", indexes = { @Index(name = "idx_status", columnList = "status"),
		@Index(name = "idx_assignee", columnList = "assignee"),
		@Index(name = "idx_enquiry_date", columnList = "enqiryDate"),
		@Index(name = "idx_status_assignee_enquiry", columnList = "status, assignee, enqiryDate") })
public class Customers extends Auditable<String> {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name = "name", nullable = false)
	private String name;

	@Column(name = "cid", nullable = false, unique = true)
	private String cid;

	@Column(name = "mobile_number", nullable = false, unique = true)
	private String mobileNumber;

	@Column(name = "qualification", nullable = false)
	private String qualification;

	@Column(name = "department")
	private String department;

	@Column(name = "passedout_year", nullable = false)
	private int passedOutYear;

	@Column(name = "priority", nullable = false)
	private String priority;

	@Column(name = "gender", nullable = false)
	private String gender;

	@Column(name = "class_type", nullable = false)
	private String classType;

	@ManyToOne(targetEntity = FresherOrExprience.class, cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name = "fresher_or_exprience", referencedColumnName = "code", nullable = false)
	private FresherOrExprience fresherOrExprience;

	@ManyToOne(targetEntity = Leads.class, cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name = "leads", referencedColumnName = "code", nullable = false)
	private Leads leads;

	@ManyToOne(targetEntity = Courses.class, cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name = "course", referencedColumnName = "code", nullable = false)
	private Courses course;

	@ManyToOne(targetEntity = Status.class, cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name = "status", referencedColumnName = "code", nullable = false)
	private Status status;

	@ManyToOne(targetEntity = Branch.class, cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name = "branch", referencedColumnName = "branch_code")
	private Branch branch;

	@ManyToOne(targetEntity = AppUsers.class, cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name = "assignee", referencedColumnName = "uid", nullable = false)
	private AppUsers assignee;

	@ManyToOne(targetEntity = AppUsers.class, cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name = "reporting", referencedColumnName = "uid", nullable = false)
	private AppUsers reporting;

	@Column(name = "enqiry_date", nullable = false)
	private String enquiryDate;

	@Column(name = "location", nullable = false)
	private String location;

	@Column(name = "join_date")
	private String joinDate;

	@Column(name = "complete_date")
	private String completeDate;

	@Column(name = "email_id")
	private String emailId;

	@Column(name = "profile", columnDefinition = "text")
	private String profile;
}
