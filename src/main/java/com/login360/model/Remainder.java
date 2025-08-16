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
@Table(name = "remainder",uniqueConstraints = @UniqueConstraint(columnNames = {"customer","r_date","status"}))
public class Remainder extends Auditable<String>{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@ManyToOne(targetEntity = Customers.class)
	@JoinColumn(name = "customer", referencedColumnName = "cid", nullable = false)
	private Customers customer;

	@Column(name = "rDate", nullable = false)
	private String rDate;

	@Column(name = "description")
	private String description;
	
	@Column(name="status")
	private String status;
	
	@ManyToOne(targetEntity = AppUsers.class)
	@JoinColumn(name = "assignes", referencedColumnName = "uid")
	private AppUsers assignee;
	

}
