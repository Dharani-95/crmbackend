package com.login360.services;

import java.util.List;

import com.login360.dto.FresherOrExprienceDto;
import com.login360.model.FresherOrExprience;

public interface FresherOrExprienceService {

	FresherOrExprience saveOrUpdateFresherOrExprience(FresherOrExprienceDto fresherOrExprienceDto);

	List<FresherOrExprienceDto> getAllFresherOrExprience();

	List<FresherOrExprienceDto> getActiveFresherOrExprience();

	FresherOrExprience getFresherOrExprience(String code);

}
