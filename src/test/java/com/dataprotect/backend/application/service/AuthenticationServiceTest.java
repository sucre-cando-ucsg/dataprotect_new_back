package com.dataprotect.backend.application.service;

import com.dataprotect.backend.application.port.out.UserCredentialPort;
import com.dataprotect.backend.domain.model.AuthenticatedUser;
import com.dataprotect.backend.infrastructure.adapters.out.security.TokenProvider;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.BadCredentialsException;

import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthenticationServiceTest {

    @Mock
    private UserCredentialPort userCredentialPort;

    @Mock
    private TokenProvider tokenProvider;

    @InjectMocks
    private AuthenticationService authenticationService;

    @Test
    void shouldReturnTokenWhenCredentialsAreValid() {
        when(userCredentialPort.validateCredentials("admin", "admin123"))
                .thenReturn(Optional.of(new AuthenticatedUser("admin", Set.of("ROLE_USER"))));
        when(tokenProvider.createToken(any())).thenReturn("token-value");

        String token = authenticationService.login("admin", "admin123");

        assertEquals("token-value", token);
    }

    @Test
    void shouldThrowWhenCredentialsAreInvalid() {
        when(userCredentialPort.validateCredentials("wrong", "wrong")).thenReturn(Optional.empty());

        assertThrows(BadCredentialsException.class, () -> authenticationService.login("wrong", "wrong"));
    }
}
