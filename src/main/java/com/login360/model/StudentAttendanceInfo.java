package com.login360.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "student_attendance_info", uniqueConstraints = @UniqueConstraint(columnNames = { "att_date", "batch" }))
public class StudentAttendanceInfo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name = "att_date", nullable = false)
	private String attDate;

	@ManyToOne(targetEntity = SyllabusTopics.class)
	@JoinColumn(name = "syllabus_topic", referencedColumnName = "id",nullable = false)
	private SyllabusTopics syllabusTopics;

	@Column(name = "description")
	private String description;
	
	@Column(name="status",nullable = false)
	private String status;

	@ManyToOne(targetEntity = Batches.class)
	@JoinColumn(name = "batch", referencedColumnName = "id", nullable = false)
	private Batches batch;

}
