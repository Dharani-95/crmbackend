package com.login360.web;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.login360.dto.DashBoardTransactionDto;
import com.login360.services.TransactionService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/report/email")
public class UnAuthController {

	@Autowired
	private TransactionService transactionService;

	@GetMapping("/today/payment")
	public ResponseEntity<Map<String, Object>> getPayment() {
		log.info("Fetching today's transactions for payment");
		try {
			final DashBoardTransactionDto dashBoardTransactionDto = transactionService.getTransactionByToday();
			if (dashBoardTransactionDto != null) {
				log.info("Today's transactions fetched successfully");
				return new ResponseEntity<>(Map.of("transactions", "Email Triggerd"), HttpStatus.OK);
			} else {
				log.info("No transactions found for today");
				return new ResponseEntity<>(Map.of("message", "No transactions found for today"), HttpStatus.OK);
			}
		} catch (Exception e) {
			log.error("Error fetching today's transactions: {}", e.getMessage(), e);
			return new ResponseEntity<>(Map.of("message", "Error fetching today's transactions"),
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
