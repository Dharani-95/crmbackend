package com.login360.web;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.login360.dto.DashBoardTransactionDto;
import com.login360.dto.JwtTokenInfo;
import com.login360.dto.TransactionsDto;
import com.login360.model.Transaction;
import com.login360.services.TransactionService;
import com.login360.util.FrameResponseUtil;
import com.login360.util.JwtServiceUtil;
import com.login360.util.ResponseMessageUtil;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/transaction")
public class TransactionController {

//	@Value("${webhook_rzp_secret}")
//	private String razorPaySecret;
//
//	@PostMapping("/webhook")
//	public ResponseEntity<String> handleWebhook(@RequestBody String payload,
//			@RequestHeader("X-Razorpay-Signature") String signature) {
//		if (WebhookUtils.verifySignature(payload, signature, razorPaySecret)) {
//			log.info("handleWebhook", payload);
//			System.out.println(payload);
//			return new ResponseEntity<>("Received", HttpStatus.OK);
//		} else {
//			return new ResponseEntity<>("Invalid signature", HttpStatus.BAD_REQUEST);
//		}
//	}

	private final TransactionService transactionService;

	private final JwtServiceUtil jwtServiceUtil;

	public TransactionController(TransactionService transactionService, JwtServiceUtil jwtServiceUtil) {
		this.transactionService = transactionService;
		this.jwtServiceUtil = jwtServiceUtil;
	}

	@PostMapping("/save")
	public ResponseEntity<Map<String, Object>> saveTransactionInfo(@RequestBody TransactionsDto transactionsDto) {
		log.debug("saveTransactionInfo {}", transactionsDto.getAssigneeName());
		try {
			final Transaction transaction = transactionService.saveOrUpdateTransaction(transactionsDto);
			return transaction != null
					? FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, HttpStatus.CREATED)
					: FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			log.error("Error saving transaction info: {}", e.getMessage(), e);
			return FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/customer")
	public ResponseEntity<List<TransactionsDto>> getTransactionByCustomer(@RequestParam String cid) {
		log.info("getTransactionByCustomer for cid: {}", cid);
		try {
			final List<TransactionsDto> transactions = transactionService.getTransactionByCustomer(cid);
			return new ResponseEntity<>(transactions, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error fetching transactions for customer with cid {}: {}", cid, e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/getall")
	public ResponseEntity<List<TransactionsDto>> getAllTransaction(HttpServletRequest request) {
		log.info("getAllTransaction");
		try {
			final JwtTokenInfo jwtTokenInfo = jwtServiceUtil.getTokenInfo(request);
			final List<TransactionsDto> transactions = transactionService.getAllTransaction(jwtTokenInfo);
			return new ResponseEntity<>(transactions, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error fetching all transactions: {}", e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/week/chart")
	public ResponseEntity<Map<String, Object>> getWeekChartTransaction() {
		log.info("getWeekChartTransaction");
		try {
			final Map<String, Object> chartData = transactionService.transactionChart();
			return new ResponseEntity<>(chartData, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error fetching week chart transaction data: {}", e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/dashboard")
	public ResponseEntity<DashBoardTransactionDto> getDashboard() {
		log.info("getDashboard");
		try {
			final DashBoardTransactionDto dashboardData = transactionService.getTransactionByDate();
			return new ResponseEntity<>(dashboardData, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error fetching dashboard data: {}", e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Map<String, Object>> deleteTransaction(@PathVariable long id) {
		log.debug("deleteTransaction for id: {}", id);
		try {
			final boolean isDeleted = transactionService.deleteTransaction(id);
			return isDeleted ? FrameResponseUtil.generateResponse(ResponseMessageUtil.DELETED, HttpStatus.OK)
					: FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			log.error("Error deleting transaction with id {}: {}", id, e.getMessage(), e);
			return FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}
