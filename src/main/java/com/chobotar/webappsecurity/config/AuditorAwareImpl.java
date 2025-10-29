package com.chobotar.webappsecurity.config;


/*
    @author  User
    @project  Web-app-security
    @class  AuditAwareImpl
    @version  1.0.0
    @since  29.10.2025 - 22.02
*/

import org.springframework.data.domain.AuditorAware;

import java.util.Optional;

public class AuditorAwareImpl implements AuditorAware<String> {

    @Override
    public Optional<String> getCurrentAuditor() {
        return Optional.of(System.getProperty("user.name"));
    }

}
