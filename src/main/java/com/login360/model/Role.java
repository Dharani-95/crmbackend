package com.login360.model;

import java.io.Serializable;

import com.login360.audit.Auditable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "role")
public class Role extends Auditable<String> implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -8149009198475125262L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name = "code", unique = true, nullable = false, length = 50)
	private String code;

	@Column(name = "name", unique = true, nullable = false, length = 150)
	private String name;

	@Column(name = "description")
	private String description;

	@Column(name = "active")
	private boolean active;

}
