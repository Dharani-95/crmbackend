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
@Table(name = "syllabus")
public class Syllabus extends Auditable<String> {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name = "title", nullable = false, unique = true)
	private String title;

	@ManyToOne(targetEntity = Courses.class)
	@JoinColumn(name = "course", referencedColumnName = "code",nullable = false)
	private Courses course;

	@Column(name = "status", nullable = false)
	private String status;

	@Column(name = "description")
	private String description;

}
