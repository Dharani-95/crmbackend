package com.login360.services;

import java.util.List;
import java.util.Map;

import com.login360.dto.DashBoardTransactionDto;
import com.login360.dto.JwtTokenInfo;
import com.login360.dto.TransactionsDto;
import com.login360.model.Transaction;

public interface TransactionService {

	Transaction saveOrUpdateTransaction(TransactionsDto transactionsDto);

	List<TransactionsDto> getTransactionByCustomer(String cid);

	List<TransactionsDto> getAllTransaction(JwtTokenInfo jwtTokenInfo);

	DashBoardTransactionDto getTransactionByDate();
	
	DashBoardTransactionDto getTransactionByDay();

	boolean deleteTransaction(long id);

	Map<String, Object> transactionChart();

	TransactionsDto frameResponse(Transaction transaction);

	DashBoardTransactionDto getTransactionByToday();
	
	
}
