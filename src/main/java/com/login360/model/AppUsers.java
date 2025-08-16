package com.login360.model;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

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
@Table(name = "app_users")
public class AppUsers extends Auditable<String> implements UserDetails {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name = "uid", unique = true, nullable = false)
	private String uid;

	@Column(name = "username", nullable = false, unique = true, length = 100)
	private String userName;

	@Column(name = "email", nullable = false, length = 100,unique = true)
	private String email;

	@Column(name = "password", nullable = false, length = 150)
	private String password;

	@ManyToOne(targetEntity = Department.class)
	@JoinColumn(name = "department", referencedColumnName = "code", nullable = false)
	private Department department;

	@ManyToOne(targetEntity = Designation.class)
	@JoinColumn(name = "designation", referencedColumnName = "code", nullable = false)
	private Designation designation;

	@ManyToOne(targetEntity = Role.class)
	@JoinColumn(name = "role", referencedColumnName = "code", nullable = false)
	private Role role;

	@Column(name = "active")
	private boolean active;

	@Column(name = "mobileNumber",nullable = false,unique = true)
	private String mobileNumber;

	@Column(name = "gender",nullable = false)
	private String gender;
	
	@Column(name="profile",columnDefinition = "text")
	private String profile;
	
	@Column(name="reporting_id")
	private String reportingId;
	
	@Column(name="joining_date")
	private String joiningDate;

	@Column(name="color")
	private String color;
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return List.of();
	}

	@Override
	public String getUsername() {
		return userName;
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return false;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return false;
	}

	@Override
	public boolean isEnabled() {
		return false;
	}

}
