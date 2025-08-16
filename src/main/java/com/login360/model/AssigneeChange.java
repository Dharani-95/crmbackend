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
@Table(name = "assignee_change",uniqueConstraints = @UniqueConstraint(columnNames = {"assign_date","assignee_from"}))
public class AssigneeChange extends Auditable<String> {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Column(name="assign_date")
	private String assignDate;
	
	@ManyToOne(targetEntity = AppUsers.class)
	@JoinColumn(name = "assignee_from", referencedColumnName = "uid", nullable = false)
	private AppUsers assigneeFrom;
	
	@ManyToOne(targetEntity = AppUsers.class)
	@JoinColumn(name = "assignee_to", referencedColumnName = "uid", nullable = false)
	private AppUsers assigneeTo;
	
	@Column(name="status" ,nullable = false)
	private String status;
	
	@Column(name="active",nullable = false)
	private boolean active;
	
	
}
