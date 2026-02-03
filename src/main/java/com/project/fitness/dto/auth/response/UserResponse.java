package com.project.fitness.dto.auth.response;

import com.project.fitness.enums.auth.Role;

import java.util.List;

public record UserResponse(String id, String email, String firstName, String lastName, List<Role> roles) {
}