package com.login360.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name="project_information")
public class ProjectInformation {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="start_date")
	private String startDate;
	
	@Column(name="end_date")
	private String endDate;
	
	@Column(name="domain")
	private String domain;
	
	@Column(name="project_title")
	private String projectTitle;
	
	@Column(name="url")
	private String url;
	
	@Column(name="project_name")
	private String projectName;
	
	@Column(name = "status")
	private String status;
	
	@Column(name="project_description")
	private String projectDescription;
	
	@Column(name="role_and_responsibility")
	private String roleAndResponsibility;
	
	@ManyToOne(targetEntity = StudentOnboard.class)
	@JoinColumn(name = "studentId", referencedColumnName = "id", nullable = false)
	private StudentOnboard studentOnboard;
	
}
