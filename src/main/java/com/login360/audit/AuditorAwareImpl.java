package com.login360.audit;

import java.util.Optional;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.lang.NonNull;
import org.springframework.security.core.context.SecurityContextHolder;

import com.login360.model.AppUsers;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Configuration
public class AuditorAwareImpl implements AuditorAware<String> {

	@Override
	public @NonNull Optional<String> getCurrentAuditor() {
		try {
			return SecurityContextHolder.getContext().getAuthentication() == null
					|| SecurityContextHolder.getContext().getAuthentication().getName().isEmpty()
							? Optional.of("SYSTEM")
							: Optional.of(
									((AppUsers) SecurityContextHolder.getContext().getAuthentication().getPrincipal())
											.getUsername());
		} catch (Exception e) {
			log.warn("Error in getting current auditor {}", e.getMessage());
			return Optional.of("SYSTEM");
		}
	}
}