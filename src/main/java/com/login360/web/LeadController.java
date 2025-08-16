package com.login360.web;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.login360.dto.LeadsDto;
import com.login360.model.Leads;
import com.login360.services.LeadsService;
import com.login360.util.FrameResponseUtil;
import com.login360.util.ResponseMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/lead")
public class LeadController {

	private final LeadsService leadsService;

	public LeadController(LeadsService leadsService) {
		this.leadsService = leadsService;
	}

	@PostMapping("/save")
	public ResponseEntity<Map<String, Object>> saveLead(@RequestBody LeadsDto leadsDto) {
		try {
			log.debug("saveLead {}", leadsDto.toString());
			final Leads lead = leadsService.saveOrUpdateLeads(leadsDto);
			return lead != null ? FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, HttpStatus.OK)
					: FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			log.error("Error saving lead: ", e);
			return FrameResponseUtil.generateResponse("Failed to save lead", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/get/all")
	public ResponseEntity<List<LeadsDto>> getAllLeads() {
		try {
			log.info("getAllLeads");
			final List<LeadsDto> leads = leadsService.getAllLeads();
			return new ResponseEntity<>(leads, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error retrieving leads: ", e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/get/active")
	public ResponseEntity<List<LeadsDto>> getActiveLeads() {
		try {
			log.info("getActiveLeads");
			final List<LeadsDto> activeLeads = leadsService.getActiveLeads();
			return new ResponseEntity<>(activeLeads, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error retrieving active leads: ", e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
