package com.login360.services.impl;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.jxls.common.Context;
import org.jxls.util.JxlsHelper;
import org.springframework.dao.DataAccessException;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
// import org.springframework.transaction.annotation.Transactional; 

import com.login360.dao.TransactionRepositoryImpl;
import com.login360.dto.TransactionSearchDto;
import com.login360.dto.TransactionsDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.model.Transaction;
import com.login360.services.TransactionReportSerivce;
import com.login360.services.TransactionService;
import com.login360.spec.TransactionReportSpecification;

import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class TransactionReportServiceImpl implements TransactionReportSerivce {

	private final TransactionService transactionService;
	private final TransactionRepositoryImpl transactionRepositoryImpl;

	public TransactionReportServiceImpl(TransactionService transactionService,
			TransactionRepositoryImpl transactionRepositoryImpl) {
		this.transactionService = transactionService;
		this.transactionRepositoryImpl = transactionRepositoryImpl;
	}

	@Override
	public List<TransactionsDto> searchTransactionDetails(TransactionSearchDto transactionSearchDto) {
		log.info("searchTransactionDetails");
		try {
			final Specification<Transaction> spec = TransactionReportSpecification
					.filterByCriteria(transactionSearchDto);
			final List<Transaction> transactions = transactionRepositoryImpl.findAll(spec);
			return transactions.stream().map(transactionService::frameResponse).toList();
		} catch (DataAccessException e) {
			log.error("Database error occurred: {}", e.getMessage());
			return Collections.emptyList();
		} catch (IllegalArgumentException e) {
			log.error("Invalid input criteria: {}", e.getMessage());
			return Collections.emptyList();
		} catch (Exception e) {
			log.error("Unexpected error: {}", e.getMessage());
			return Collections.emptyList();
		}
	}

	@Override
	public ByteArrayOutputStream downloadTransactionReport(TransactionSearchDto transactionSearchDto,
			HttpServletResponse response) {
		log.info("downloadTransactionReport");
		try {
			final Specification<Transaction> spec = TransactionReportSpecification
					.filterByCriteria(transactionSearchDto);
			final List<TransactionsDto> transactionList = transactionRepositoryImpl.findAll(spec).stream()
					.map(transactionService::frameResponse).collect(Collectors.toList());
			return generateReport(transactionList, transactionSearchDto);
		} catch (DataAccessException e) {
			log.error("Database error during report generation: {}", e.getMessage());
			throw new CustomRuntimeException("Unable to generate report due to database issues.");
		} catch (Exception e) {
			log.error("Unexpected error during report generation: {}", e.getMessage());
			throw new CustomRuntimeException("An unexpected error occurred while generating the report.");
		}
	}

	private ByteArrayOutputStream generateReport(List<TransactionsDto> transactionList,
			TransactionSearchDto transactionSearchDto) {
		log.info("generateReport");
		try (InputStream is = getClass().getClassLoader().getResourceAsStream("templates/transaction_report.xls")) {
			if (is == null) {
				throw new FileNotFoundException("Template file not found.");
			}
			try (ByteArrayOutputStream os = new ByteArrayOutputStream()) {
				final Context context = new Context();
				context.putVar("transaction", transactionList);
				context.putVar("key", transactionSearchDto);
				JxlsHelper.getInstance().processTemplate(is, os, context);
				return os;
			} catch (IOException e) {
				log.error("Error while processing the Excel template: {}", e.getMessage());
				throw new CustomRuntimeException("Error while processing the Excel template.");
			}
		} catch (FileNotFoundException e) {
			log.error("Template file missing: {}", e.getMessage());
			throw new CustomRuntimeException("The Excel template file was not found.");
		} catch (Exception e) {
			log.error("Unexpected error during report generation: {}", e.getMessage());
			throw new CustomRuntimeException("An unexpected error occurred while generating the report.");
		}
	}

}
