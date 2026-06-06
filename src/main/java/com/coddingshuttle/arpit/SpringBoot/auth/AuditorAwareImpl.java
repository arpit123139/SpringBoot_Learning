package com.coddingshuttle.arpit.SpringBoot.auth;

import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class AuditorAwareImpl implements AuditorAware<String> {
    @Override
    public Optional<String> getCurrentAuditor() {
        //get security Context
        //get authentication
        //get the user who has logged in
        return Optional.of("Arpit kumar Gajya");
    }
}
