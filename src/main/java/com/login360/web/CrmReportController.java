package com.login360.web;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.login360.dto.CrmSearchDto;
import com.login360.dto.CustomerDto;
import com.login360.services.CrmReportService;
import com.login360.util.FrameResponseUtil;

import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/crm")
public class CrmReportController {

	private final CrmReportService crmReportService;

	public CrmReportController(CrmReportService crmReportService) {
		this.crmReportService = crmReportService;
	}

	@PostMapping("/search")
	public ResponseEntity<?> searchCrmReport(@RequestBody CrmSearchDto crmSearchDto) {
		log.info("searchCrmReport - Received request");
		if (crmSearchDto == null || crmSearchDto.getSearchType() == null || crmSearchDto.getSearchType().isEmpty()) {
			return FrameResponseUtil.generateResponse("Invalid search criteria", HttpStatus.BAD_REQUEST);
		}
		try {
			final List<CustomerDto> customerDetails = crmReportService.searchCustomersDetails(crmSearchDto);
			return new ResponseEntity<>(customerDetails, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error occurred while searching CRM report", e);
			return FrameResponseUtil.generateResponse("An error occurred while processing the request",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PostMapping("/download")
	public ResponseEntity<?> downloadCrmReport(@RequestBody CrmSearchDto crmSearchDto, HttpServletResponse response) {
		log.info("downloadCrmReport - Received request");
		if (crmSearchDto == null || crmSearchDto.getSearchType() == null || crmSearchDto.getSearchType().isEmpty()) {
			return FrameResponseUtil.generateResponse("Invalid search criteria for download", HttpStatus.BAD_REQUEST);
		}
		try (ByteArrayOutputStream out = crmReportService.downloadCrmReport(crmSearchDto, response)) {
			final HttpHeaders headers = new HttpHeaders();
			headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=crm_report.xls");
			headers.add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_OCTET_STREAM_VALUE);
			return ResponseEntity.ok().headers(headers)
					.body(new InputStreamResource(new ByteArrayInputStream(out.toByteArray())));
		} catch (Exception e) {
			log.error("Error occurred while downloading CRM report", e);
			return FrameResponseUtil.generateResponse("An error occurred while generating the report",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
