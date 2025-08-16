package com.login360.services;

import java.util.List;
import java.util.Map;

import com.login360.dto.DashboardInfoDto;
import com.login360.dto.FollowupDto;

public interface DashboardService {

	DashboardInfoDto getDashboardInfo();
	List<FollowupDto> getFollowupToday();
	Map<String, Object> getProgress();

}
