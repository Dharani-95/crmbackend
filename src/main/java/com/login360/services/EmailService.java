package com.login360.services;

public interface EmailService {

	void sendEmail(String to, String subject, String body);

	void email(String headers, String to);

}
