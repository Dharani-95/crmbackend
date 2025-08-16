package com.login360.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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

@Getter
@Setter
@Entity
@Table(name = "mock_validation_info")
@AllArgsConstructor
@NoArgsConstructor
public class MockValidationInfo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "validation_date", nullable = false)
	private String validationDate;

	@ManyToOne(targetEntity = Batches.class)
	@JoinColumn(name = "batch", referencedColumnName = "id", nullable = false)
	private Batches batch;
	
	@Column(name = "total_marks", nullable = false)
	private Integer totalMarks;
}
