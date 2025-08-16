package com.login360.web;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.login360.dto.FollowupDto;
import com.login360.model.Followup;
import com.login360.services.FollowupService;
import com.login360.util.FrameResponseUtil;
import com.login360.util.ResponseMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/followup")
public class FollowupController {
	
	private final FollowupService followupService;

	public FollowupController(FollowupService followupService) {
		this.followupService=followupService;
	}
	
    @PostMapping("/save")
    public ResponseEntity<Map<String, Object>> saveFollowup(@RequestBody FollowupDto followupDto) {
        log.debug("saveFollowup {}", followupDto.toString());
        try {
            final Followup followup = followupService.saveOrUpdateFollowup(followupDto);   
            if (followup != null) {
                log.info("Successfully saved follow-up for customer ID: {}", followupDto.getCustomerName());
                return FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, HttpStatus.OK);
            } else {
                log.error("Failed to save follow-up for customer ID: {}", followupDto.getCustomerName());
                return FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
            }
        } catch (Exception e) {
            log.error("Error occurred while saving follow-up: {}", e.getMessage());
            return FrameResponseUtil.generateResponse("An error occurred while saving the follow-up", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/get/customer/{cid}")
    public ResponseEntity<List<FollowupDto>> getCustomerFollowup(@PathVariable String cid) {
        log.info("Fetching follow-ups for customer ID: {}", cid);
        try {
           final List<FollowupDto> followups = followupService.getAllFollowupByCustomer(cid);
            return new ResponseEntity<>(followups, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error occurred while fetching follow-ups for customer ID {}: {}", cid, e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/today/details")
    public ResponseEntity<List<FollowupDto>> getTodayFollowupDetails() {
        log.info("Fetching today's follow-up details");
        try {
           final List<FollowupDto> todayFollowups = followupService.getTodayFollowupDetails();
            return new ResponseEntity<>(todayFollowups, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error occurred while fetching today's follow-up details: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
	
	

}
