package com.login360.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.login360.exception.CustomRuntimeException;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Configuration
public class RazorpayConfig {

	@Value("${rzp_key_id}")
	private String razorpayKeyId;

	@Value("${rzp_key_secret}")
	private String razorpayKeySecret;

	@Bean
	RazorpayClient razorpayClient() {
		try {
			return new RazorpayClient(razorpayKeyId, razorpayKeySecret);
		} catch (RazorpayException e) {
			log.error(e.getMessage());
			throw new CustomRuntimeException(e.getMessage());
		}
	}

}
