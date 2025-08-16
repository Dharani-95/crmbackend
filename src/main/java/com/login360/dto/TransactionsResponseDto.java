package com.login360.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class TransactionsResponseDto {
	
	public long id;
	private String title;
	private String type;
	private String tdate;
	private double amount;
	private String tid;
	private String description;
}
