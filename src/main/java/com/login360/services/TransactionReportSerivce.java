package com.login360.services;

import java.io.ByteArrayOutputStream;
import java.util.List;

import com.login360.dto.TransactionSearchDto;
import com.login360.dto.TransactionsDto;

import jakarta.servlet.http.HttpServletResponse;

public interface TransactionReportSerivce {

	List<TransactionsDto> searchTransactionDetails(TransactionSearchDto transactionSearchDto);

	ByteArrayOutputStream downloadTransactionReport(TransactionSearchDto transactionSearchDto,
			HttpServletResponse response);
}
