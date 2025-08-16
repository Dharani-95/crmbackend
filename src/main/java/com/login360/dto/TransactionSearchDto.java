package com.login360.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class TransactionSearchDto {

	private String fromDate;
	
	private String toDate;
	
	private String branchCode;
}
