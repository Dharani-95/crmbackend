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
@Table(name = "follow_up")
public class Followup extends Auditable<String> {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@ManyToOne(targetEntity = Customers.class)
	@JoinColumn(name = "customer", referencedColumnName = "cid",nullable = false)
	private Customers customer;

	@Column(name = "fdate", nullable = false)
	private String fdate;

	@Column(name = "fcontent", columnDefinition = "text")
	private String fcontent;

	@ManyToOne(targetEntity = AppUsers.class)
	@JoinColumn(name = "assignee", referencedColumnName = "uid", nullable = false)
	private AppUsers assignee;

}
