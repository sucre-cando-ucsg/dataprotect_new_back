package com.dataprotect.backend.infrastructure.adapters.out.security;

import com.dataprotect.backend.domain.model.AuthenticatedUser;

public interface TokenProvider {
    String createToken(AuthenticatedUser user);
}
