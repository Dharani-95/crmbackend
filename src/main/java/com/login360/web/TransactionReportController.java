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

import com.login360.dto.TransactionSearchDto;
import com.login360.dto.TransactionsDto;
import com.login360.services.TransactionReportSerivce;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/transaction/report")
public class TransactionReportController {

	private final TransactionReportSerivce transactionReportService;

	public TransactionReportController(TransactionReportSerivce transactionReportService) {
		this.transactionReportService = transactionReportService;
	}

	@PostMapping("/search")
	public ResponseEntity<List<TransactionsDto>> searchTransactionReport(
			@RequestBody @Valid TransactionSearchDto transactionSearchDto) {
		log.info("searchTransactionReport with search criteria: {}", transactionSearchDto);

		try {
			final List<TransactionsDto> transactionReports = transactionReportService
					.searchTransactionDetails(transactionSearchDto);
			return new ResponseEntity<>(transactionReports, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error occurred while searching transaction report: {}", e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PostMapping("/download")
	public ResponseEntity<InputStreamResource> downloadTransactionReport(
			@RequestBody @Valid TransactionSearchDto transactionSearchDto, HttpServletResponse response) {
		log.info("downloadTransactionReport for search criteria: {}", transactionSearchDto);
		try {
			final ByteArrayOutputStream out = transactionReportService.downloadTransactionReport(transactionSearchDto,
					response);
			final HttpHeaders headers = new HttpHeaders();
			headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=transaction_report.xlsx");
			headers.add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_OCTET_STREAM_VALUE);
			return ResponseEntity.ok().headers(headers)
					.body(new InputStreamResource(new ByteArrayInputStream(out.toByteArray())));

		} catch (Exception e) {
			log.error("Error occurred while downloading transaction report: {}", e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
