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
@Table(name = "syllabus_topics")
public class SyllabusTopics extends Auditable<String> {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name = "title", nullable = false)
	private String title;

	@Column(name = "topic_number", nullable = false)
	private String topicNumber;

	@ManyToOne(targetEntity = Syllabus.class)
	@JoinColumn(name = "syllabus", referencedColumnName = "id", nullable = false)
	private Syllabus syllabus;

	@Column(name = "estimation",nullable = false)
	private double estimation;

	@Column(name = "description")
	private String description;

	@Column(name = "status",nullable = false)
	private String status;

}
