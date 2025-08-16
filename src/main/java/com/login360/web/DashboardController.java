package com.login360.web;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.login360.dto.DashboardInfoDto;
import com.login360.dto.FollowupDto;
import com.login360.services.DashboardService;
import com.login360.util.FrameResponseUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/dashboard")
public class DashboardController {

	private final DashboardService dashboardService;

	public DashboardController(DashboardService dashboardService) {
		this.dashboardService = dashboardService;
	}

	@GetMapping("/basic/info")
	public ResponseEntity<?> getDashboardInfo() {
		log.info("Fetching dashboard info");
		try {
			final DashboardInfoDto dashboardInfo = dashboardService.getDashboardInfo();
			if (dashboardInfo != null) {
				log.info("Successfully retrieved dashboard info");
				return new ResponseEntity<>(dashboardInfo, HttpStatus.OK);
			} else {
				log.warn("Dashboard info not found");
				return FrameResponseUtil.generateResponse("Dashboard info not found", HttpStatus.NOT_FOUND);
			}
		} catch (Exception e) {
			log.error("Error occurred while fetching dashboard info", e);
			return FrameResponseUtil.generateResponse("An error occurred while fetching dashboard info",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/followups")
	public List<FollowupDto> getFollowups() {
		log.info("getFollowups");
		return dashboardService.getFollowupToday();
	}

	@GetMapping("/progress")
	public Map<String, Object> getProgres() {
		log.info("getProgres");
		return dashboardService.getProgress();
	}
}
