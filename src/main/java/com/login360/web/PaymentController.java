package com.login360.web;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.login360.dto.PaymentLinkDto;
import com.login360.exception.PaymentLinkCreationException;
import com.login360.services.PaymentLinkService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/service/payment")
public class PaymentController {

	private final PaymentLinkService paymentLinkService;

	public PaymentController(PaymentLinkService paymentLinkService) {
		this.paymentLinkService = paymentLinkService;
	}

	@PostMapping("/create-payment-link")
	public ResponseEntity<Map<String, Object>> createPaymentLink(@RequestBody PaymentLinkDto paymentLinkDto) {
		try {
			log.debug("Creating payment link for: {}", paymentLinkDto.toString());
			final String paymentLink = paymentLinkService.createPaymentLink(paymentLinkDto);
			final Map<String, Object> response = new HashMap<>();
			response.put("paymentLink", paymentLink);
			return ResponseEntity.ok(response);
		} catch (PaymentLinkCreationException e) {
			log.error("Error creating payment link: {}", e.getMessage(), e);
			final Map<String, Object> errorResponse = new HashMap<>();
			errorResponse.put("message", "Failed to create payment link. Please check the payment details.");
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
		} catch (Exception e) {
			log.error("Unexpected error: {}", e.getMessage(), e);
			final Map<String, Object> errorResponse = new HashMap<>();
			errorResponse.put("message", "Failed to create payment link due to a server error.");
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
		}
	}

}
