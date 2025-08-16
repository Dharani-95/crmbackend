package com.login360.util;

import java.util.Base64;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class WebhookUtils {
	
	 private static final String HMAC_SHA256 = "HmacSHA256";

	    public static boolean verifySignature(String payload, String receivedSignature, String secret) {
	        try {
	            SecretKeySpec keySpec = new SecretKeySpec(secret.getBytes(), HMAC_SHA256);
	            Mac mac = Mac.getInstance(HMAC_SHA256);
	            mac.init(keySpec);
	            byte[] hash = mac.doFinal(payload.getBytes());
	            String computedSignature = Base64.getEncoder().encodeToString(hash);
	            return computedSignature.equals(receivedSignature);
	        } catch (Exception e) {
	            return false;
	        }
	    }

}
