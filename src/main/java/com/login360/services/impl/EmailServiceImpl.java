package com.login360.services.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
// import org.springframework.transaction.annotation.Transactional; 

import com.login360.services.EmailService;
import com.login360.util.DateUtil;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class EmailServiceImpl implements EmailService {

	private final JavaMailSender mailSender;
	private final String emailFrom;

	public EmailServiceImpl(JavaMailSender mailSender, @Value("${email.from}") String emailFrom) {
		this.mailSender = mailSender;
		this.emailFrom = emailFrom;
	}

	@Override
	public void sendEmail(String to, String subject, String body) {
		log.info("sendEmail");
		final SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(to);
		message.setSubject(subject);
		message.setText(body);
		message.setFrom(emailFrom);
		try {
			mailSender.send(message);
		} catch (MailException e) {
			log.error("Error sending email: {}", e.getMessage());
		}
	}

	@Override
	public void email(String headers, String to) {
		final MimeMessage mes = mailSender.createMimeMessage();
		try {
			final MimeMessageHelper message = new MimeMessageHelper(mes, true);
			message.setTo(to);
			message.setSubject("Transaction Report :- " + DateUtil.currentDate());
			message.setFrom(emailFrom);
			message.setText(headers, true);
			mailSender.send(mes);
		} catch (MailException | MessagingException e) {
			log.error("Error sending email: {}", e.getMessage());
		}
	}
}