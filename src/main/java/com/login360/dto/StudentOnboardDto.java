package com.login360.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentOnboardDto {
	
	private String cid;
	private String billNo;
	private List<Long> batches;
	
}
