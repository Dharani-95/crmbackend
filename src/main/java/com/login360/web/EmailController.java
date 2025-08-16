package com.login360.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.login360.services.EmailService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/email")
public class EmailController {

	private final EmailService emailService;

	public EmailController(EmailService emailService) {
		this.emailService = emailService;
	}

	@PostMapping("/send")
	public ResponseEntity<String> sendEmail(@RequestParam String to, @RequestParam String subject,
			@RequestParam String message) {
		try {
			emailService.sendEmail(to, subject, message);
			log.info("Email sent successfully to {}", to);
			return ResponseEntity.ok("Email sent successfully!");
		} catch (Exception e) {
			log.error("Failed to send email to {}: {}", to, e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Failed to send email: " + e.getMessage());
		}
	}

}
