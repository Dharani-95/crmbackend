package com.login360.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class AccountDto {

	
	private long id;
	private String title;
	private String use;
	private String description;
	private boolean status;
	private double balance;

}
