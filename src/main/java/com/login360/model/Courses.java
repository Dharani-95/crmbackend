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
@Table(name = "courses")
public class Courses extends Auditable<String> {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name = "code", unique = true, nullable = false, length = 50)
	private String code;

	@Column(name = "name", unique = true, nullable = false, length = 150)
	private String name;

	@Column(name = "description")
	private String description;

	@Column(name = "active")
	private boolean active;

	@Column(name = "profile", columnDefinition = "text")
	private String profile;

	@Column(name = "fees")
	private double fees;

	@Column(name = "duration", nullable = false)
	private String duration;

	@ManyToOne(targetEntity = CoursesType.class)
	@JoinColumn(name = "course_type", referencedColumnName = "code", nullable = false)
	private CoursesType coursesType;

	

}
