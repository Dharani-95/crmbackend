package com.login360.model;

import java.util.Date;

import com.login360.audit.Auditable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "certificate_requests")
public class CertificateRequest extends Auditable<String> {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;
	
	@Column(name = "mobile_number", unique = true, nullable = false)
	private String mobileNumber;
	
	private String fatherName;

	@ManyToOne(targetEntity = Courses.class)
	@JoinColumn(name = "course", referencedColumnName = "code", nullable = false)
	private Courses course;

	@Column(name = "profile", columnDefinition = "text")
	private String profile;

	@Column(name = "recipt", columnDefinition = "text")
	private String recipt;

	private String startDate;
	private String endDate;
	private Date requestDate;
	private String batchTimings;
	private String projectTitle;
	private String gitUrl;
	private String projectUrl;

	@ManyToOne(targetEntity = Customers.class)
	@JoinColumn(name = "customer", referencedColumnName = "cid")
	private Customers customer;

	@Enumerated(EnumType.STRING)
	private CertificateStatus status = CertificateStatus.APPLY;

	public enum CertificateStatus {
		APPLY, // Application started
		PROGRESS, // In progress
		COMPLETED, // Completed
		DISPATCHED, // Dispatched
		REJECTED // REJECTED
	}

}
