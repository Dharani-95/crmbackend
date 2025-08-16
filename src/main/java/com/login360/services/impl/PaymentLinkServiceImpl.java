package com.login360.services.impl;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

import org.json.JSONObject;
import org.springframework.stereotype.Service;

import com.login360.dto.PaymentLinkDto;
import com.login360.model.Customers;
import com.login360.services.CustomerService;
import com.login360.services.PaymentLinkService;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

@Service
public class PaymentLinkServiceImpl implements PaymentLinkService {

	private final RazorpayClient razorpayClient;

	private final CustomerService customerService;
	
	PaymentLinkServiceImpl(RazorpayClient razorpayClient, CustomerService customerService) {
		this.razorpayClient = razorpayClient;
		this.customerService = customerService;
	}

	@Override
	public String createPaymentLink(PaymentLinkDto paymentLinkDto) throws RazorpayException {
		final Customers customerData = customerService.getCustomer(paymentLinkDto.getCid());
		final JSONObject paymentLinkRequest = new JSONObject();
		paymentLinkRequest.put("amount", paymentLinkDto.getAmount());
		paymentLinkRequest.put("currency", "INR");
		paymentLinkRequest.put("accept_partial", true);
		paymentLinkRequest.put("first_min_partial_amount", 100);
		paymentLinkRequest.put("expire_by",  Instant.now().plus(20, ChronoUnit.MINUTES).getEpochSecond());
		paymentLinkRequest.put("reference_id","50" );
		paymentLinkRequest.put("description", "Payment for policy no #23456");
		final JSONObject customer = new JSONObject();
		customer.put("name", customerData.getName());
		customer.put("contact", customerData.getMobileNumber());
		customer.put("cid", customerData.getCid());
		paymentLinkRequest.put("customer", customer);
		final JSONObject notify = new JSONObject();
		notify.put("sms", true);
		notify.put("email", true);
		paymentLinkRequest.put("notify", notify);
		paymentLinkRequest.put("reminder_enable", true);
		final JSONObject notes = new JSONObject();
		notes.put("policy_name", "Login360 Courses");
		paymentLinkRequest.put("notes", notes);
		paymentLinkRequest.put("callback_url", "https://example-callback-url.com/");
		paymentLinkRequest.put("callback_method", "get");
		final PaymentLink paymentLink = razorpayClient.paymentLink.create(paymentLinkRequest);
		return paymentLink.get("short_url");
	}

}
