package com.project.fitness.dto.auth.response;

import com.project.fitness.enums.auth.TokenType;

public record TokenResponse(String accessToken, TokenType tokenType, Long expiresIn) {
}