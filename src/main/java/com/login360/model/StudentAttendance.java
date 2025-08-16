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
@Table(name = "student_attendance", uniqueConstraints = @UniqueConstraint(columnNames = { "stu_att_info",
		"student_onboard" }))
public class StudentAttendance {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@ManyToOne(targetEntity = StudentAttendanceInfo.class)
	@JoinColumn(name = "stu_att_info", referencedColumnName = "id", nullable = false)
	private StudentAttendanceInfo studentAttendanceInfo;

	@ManyToOne(targetEntity = StudentOnboard.class)
	@JoinColumn(name = "student_onboard", referencedColumnName = "id", nullable = false)
	private StudentOnboard studentOnboard;

	@Column(name = "attendance", nullable = false)
	private boolean attendance;
	
	

}
