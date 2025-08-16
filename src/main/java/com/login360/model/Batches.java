package com.login360.model;

import com.login360.audit.Auditable;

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

@Getter
@Setter
@Entity
@Table(name = "batches")
public class Batches extends Auditable<String> {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@ManyToOne(targetEntity = Courses.class)
	@JoinColumn(name = "course", referencedColumnName = "code", nullable = false)
	private Courses course;

	@Column(name = "title", unique = true, nullable = false)
	private String title;

	@Column(name = "schedule_time", nullable = false)
	private String scheduleTime;

	@Column(name = "start_date", nullable = false)
	private String startDate;
	
	@Column(name = "hall_no")
	private String hallNo;

	@Column(name = "end_date")
	private String endDate;

	@ManyToOne(targetEntity = Syllabus.class)
	@JoinColumn(name = "syllabus", referencedColumnName = "id")
	private Syllabus syllabus;

	@ManyToOne(targetEntity = AppUsers.class)
	@JoinColumn(name = "trainner", referencedColumnName = "uid", nullable = false)
	private AppUsers trainner;

	@ManyToOne(targetEntity = AppUsers.class)
	@JoinColumn(name = "alt_trainner", referencedColumnName = "uid", nullable = false)
	private AppUsers altTrainner;

	@ManyToOne(targetEntity = AppUsers.class)
	@JoinColumn(name = "reporting", referencedColumnName = "uid", nullable = false)
	private AppUsers reporting;

	@ManyToOne(targetEntity = Branch.class)
	@JoinColumn(name = "branch", referencedColumnName = "branch_code")
	private Branch branch;

	@Column(name = "class_type")
	private String classType;

	@Column(name = "description")
	private String description;

	@Column(name = "status", nullable = false)
	private String status;

}
