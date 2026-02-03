package com.project.fitness.dto.auth.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterUserRequest(
        @NotBlank()
        @Email()
        String email,

        @NotBlank()
        @Size(min = 5, max = 20)
        String password,

        @NotBlank()
        String firstName,

        @NotBlank()
        String lastName
) {
}
