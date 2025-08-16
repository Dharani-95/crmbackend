package com.login360.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DashBoardTransactionDto {
	
	private double today;
	
	private double week;
	
	private double month;
	
	private double year;
	
	private List<TransactionsDto> todayCustomer;
	
}
