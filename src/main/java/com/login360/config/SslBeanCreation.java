package com.login360.config;

import org.springframework.context.annotation.Condition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.type.AnnotatedTypeMetadata;
import org.springframework.lang.NonNull;

@Configuration
public class SslBeanCreation implements Condition {

	@Override
	public boolean matches(@NonNull ConditionContext context, @NonNull AnnotatedTypeMetadata metadata) {
		String sslEnabled = context.getEnvironment().getProperty("server.ssl.enabled");
		return sslEnabled != null ? sslEnabled.equalsIgnoreCase("true") : false;
	}
}
