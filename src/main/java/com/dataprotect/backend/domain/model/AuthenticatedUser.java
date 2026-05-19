package com.dataprotect.backend.domain.model;

import java.util.Set;

public record AuthenticatedUser(String username, Set<String> roles) {
}
