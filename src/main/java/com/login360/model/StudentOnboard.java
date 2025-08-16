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
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "student_onboard", uniqueConstraints = @UniqueConstraint(columnNames = { "customer", "batch" }))
public class StudentOnboard extends Auditable<String> {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name = "bill_number")
	public String billNumber;

	@ManyToOne(targetEntity = Customers.class)
	@JoinColumn(name = "customer", referencedColumnName = "cid", nullable = false)
	private Customers customer;

	@ManyToOne(targetEntity = Batches.class)
	@JoinColumn(name = "batch", referencedColumnName = "id", nullable = false)
	private Batches batch;

	@ManyToOne(targetEntity = Courses.class)
	@JoinColumn(name = "course", referencedColumnName = "code", nullable = false)
	private Courses course;

}
