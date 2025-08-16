package com.login360.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name="branch")
public class Branch {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	public Long id;
	
//	@Column(name="branch_code",unique = true,nullable = false) //with nullable false
	@Column(name="branch_code",unique = true)
	private String branchCode;
	
	@Column(name="branch_name",nullable = false)
	private String branchName;
	
	@Column(name="branch_address")
	private String branchAddress;
	
	@Column(name="branch_description")
	private String branchDescription;
	
}
