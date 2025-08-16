package com.login360.services;

import java.util.List;

import com.login360.dto.FollowupDto;
import com.login360.model.Followup;



public interface FollowupService {

	Followup saveOrUpdateFollowup(FollowupDto followupDto);

	List<FollowupDto> getAllFollowupByCustomer(String cid);

	long todayFollowup();

	List<FollowupDto> followupUpdate();

	List<FollowupDto> getTodayFollowupDetails();



}
