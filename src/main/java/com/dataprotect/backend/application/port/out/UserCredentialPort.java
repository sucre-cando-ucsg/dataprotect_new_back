package com.dataprotect.backend.application.port.out;

import com.dataprotect.backend.domain.model.AuthenticatedUser;

import java.util.Optional;

public interface UserCredentialPort {
    Optional<AuthenticatedUser> validateCredentials(String username, String rawPassword);
}
