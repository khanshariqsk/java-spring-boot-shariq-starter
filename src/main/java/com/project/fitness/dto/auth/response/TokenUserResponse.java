package com.project.fitness.dto.auth.response;

public record TokenUserResponse(TokenResponse token, UserResponse user) {
}