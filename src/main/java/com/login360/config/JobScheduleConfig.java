package com.login360.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;

import com.login360.services.TransactionService;

import lombok.extern.slf4j.Slf4j;

@Configuration
@Slf4j
public class JobScheduleConfig {
	
	@Autowired
	TransactionService transactionService;
	
	@Async
    @Scheduled(cron = "00 00 18 * * *")  //Every day 6pm transaction resport
	public void sendTodayTransaction() {
		log.info("Transaction schedule");
		transactionService.getTransactionByToday();
	}
}
