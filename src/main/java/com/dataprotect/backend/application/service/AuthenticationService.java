package com.dataprotect.backend.application.service;

import com.dataprotect.backend.application.port.in.LoginUseCase;
import com.dataprotect.backend.application.port.out.UserCredentialPort;
import com.dataprotect.backend.infrastructure.adapters.out.security.TokenProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService implements LoginUseCase {

    private final UserCredentialPort userCredentialPort;
    private final TokenProvider tokenProvider;

    public AuthenticationService(UserCredentialPort userCredentialPort, TokenProvider tokenProvider) {
        this.userCredentialPort = userCredentialPort;
        this.tokenProvider = tokenProvider;
    }

    @Override
    public String login(String username, String rawPassword) {
        return userCredentialPort.validateCredentials(username, rawPassword)
                .map(tokenProvider::createToken)
                .orElseThrow(() -> new BadCredentialsException("Invalid username or password"));
    }
}
