package com.dataprotect.backend.application.port.in;

public interface LoginUseCase {
    String login(String username, String rawPassword);
}
