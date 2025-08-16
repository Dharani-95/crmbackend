package com.login360.services;

import com.login360.dto.PaymentLinkDto;
import com.razorpay.RazorpayException;

public interface PaymentLinkService {

	String createPaymentLink(PaymentLinkDto paymentLinkDto) throws RazorpayException;

}
