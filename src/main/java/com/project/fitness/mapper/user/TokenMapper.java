package com.project.fitness.mapper.user;


import com.project.fitness.dto.auth.response.TokenResponse;
import com.project.fitness.dto.auth.response.UserResponse;
import com.project.fitness.entity.User;
import com.project.fitness.enums.auth.TokenType;
import org.springframework.stereotype.Component;

@Component
public class TokenMapper {
    public TokenResponse toResponse(String accessToken, TokenType tokenType, Long expiresIn) {
        return new TokenResponse(accessToken, tokenType, expiresIn);
    }
}
