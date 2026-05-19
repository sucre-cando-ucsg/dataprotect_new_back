package com.dataprotect.backend.infrastructure.adapters.out.persistence;

import com.dataprotect.backend.application.port.out.UserCredentialPort;
import com.dataprotect.backend.domain.model.AuthenticatedUser;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.Optional;

@Component
public class InMemoryUserCredentialAdapter implements UserCredentialPort {

    private final String configuredUsername;
    private final String configuredPasswordHash;
    private final PasswordEncoder passwordEncoder;

    public InMemoryUserCredentialAdapter(
            @Value("${app.auth.local-user.username}") String configuredUsername,
            @Value("${app.auth.local-user.password-hash}") String configuredPasswordHash,
            PasswordEncoder passwordEncoder
    ) {
        this.configuredUsername = configuredUsername;
        this.configuredPasswordHash = configuredPasswordHash;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Optional<AuthenticatedUser> validateCredentials(String username, String rawPassword) {
        boolean valid = configuredUsername.equals(username) && passwordEncoder.matches(rawPassword, configuredPasswordHash);
        if (!valid) {
            return Optional.empty();
        }

        return Optional.of(new AuthenticatedUser(configuredUsername, Set.of("ROLE_USER")));
    }
}
