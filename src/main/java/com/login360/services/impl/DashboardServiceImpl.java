package com.login360.services.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 

import com.login360.dto.DashboardInfoDto;
import com.login360.dto.FollowupDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.services.CustomerService;
import com.login360.services.DashboardService;
import com.login360.services.FollowupService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class DashboardServiceImpl implements DashboardService {

	private final CustomerService customerService;

	private final FollowupService followupService;

	DashboardServiceImpl(CustomerService customerService, FollowupService followupService) {
		this.customerService = customerService;
		this.followupService = followupService;
	}

	@Override
	@Transactional(readOnly = true)
	public DashboardInfoDto getDashboardInfo() {
		log.info("getDashboardInfo");
		final DashboardInfoDto dashboardInfoDto = new DashboardInfoDto();
		try {
			// Running independent tasks concurrently to improve performance
			final CompletableFuture<Void> todayEnquiriesFuture = CompletableFuture
					.runAsync(() -> dashboardInfoDto.setTodayEnqiryies(customerService.todayEnqiries()));
			final CompletableFuture<Void> todayFollowupsFuture = CompletableFuture
					.runAsync(() -> dashboardInfoDto.setTodayFollowups(followupService.todayFollowup()));

			final CompletableFuture<Void> totalCustomersFuture = CompletableFuture
					.runAsync(() -> dashboardInfoDto.setTotalCustomers(customerService.totalCustomers()));

			final CompletableFuture<Void> totalJoinersFuture = CompletableFuture
					.runAsync(() -> dashboardInfoDto.setTotalJoinners(customerService.totalJoiners()));
			CompletableFuture
					.allOf(todayEnquiriesFuture, todayFollowupsFuture, totalCustomersFuture, totalJoinersFuture).join();
		} catch (Exception e) {
			log.error("Error fetching dashboard info: {}", e.getMessage(), e);
			throw new CustomRuntimeException("Failed to load dashboard information");
		}

		return dashboardInfoDto;
	}

	@Override
	@Transactional(readOnly = true)
	public List<FollowupDto> getFollowupToday() {
		log.info("getFollowupUpdate");
		return followupService.followupUpdate();
	}

	@Override
	@Transactional(readOnly = true)
	public Map<String, Object> getProgress() {
		log.info("getProgress");
		final Map<String, Object> progress = new HashMap<>();
		progress.put("crmProgress", customerService.getCRMProgress());
		progress.put("courseEnquiryRatio", customerService.getCourseEnquiryRatio());
		return progress;
	}
}
