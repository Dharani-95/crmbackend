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
@Table(name = "student_mock_validation")
@AllArgsConstructor
@NoArgsConstructor
public class StudentMockValidation {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(targetEntity = Batches.class)
	@JoinColumn(name = "batch", referencedColumnName = "id", nullable = false)
	private Batches batch;
	
	@ManyToOne(targetEntity = StudentOnboard.class)
	@JoinColumn(name = "student_onboard", referencedColumnName = "id", nullable = false)
	private StudentOnboard studentOnboard;
	
	@ManyToOne(targetEntity = MockValidationInfo.class)
	@JoinColumn(name = "mock_validation_info", referencedColumnName = "id", nullable = false)
	private MockValidationInfo validationInfo;
	
	@Column(name = "interview_mark", nullable = false)
	private Integer interviewMark;
	
	@Column(name = "communication_mark", nullable = false)
	private Integer communicationMark;
}
