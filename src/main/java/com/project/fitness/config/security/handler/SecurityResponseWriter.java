package com.project.fitness.config.security.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.fitness.dto.common.ApiResponse;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class SecurityResponseWriter {

    private final ObjectMapper objectMapper;

    public void write(HttpServletResponse response,
                      HttpStatus status,
                      String message) throws IOException {

        ApiResponse<Void> body =
                new ApiResponse<>(false, status.value(), message, null);

        response.setStatus(status.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        objectMapper.writeValue(response.getOutputStream(), body);
    }
}
