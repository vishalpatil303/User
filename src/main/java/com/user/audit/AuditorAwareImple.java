package com.user.audit;

import java.util.Optional;

import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import com.user.security.model.Principal;

@Component("auditorProvider")
public class AuditorAwareImple implements AuditorAware<String>{

	@Override
	public Optional<String> getCurrentAuditor() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		 if (authentication == null || !authentication.isAuthenticated()) {
	            return Optional.empty();
	        }
	        //log.info("UserName ::: "+authentication.getName());
	        return Optional.of(((Principal) authentication.getPrincipal()).getUsername());
		
	}
	

}
