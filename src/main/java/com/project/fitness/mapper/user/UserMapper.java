package com.project.fitness.mapper.user;


import com.project.fitness.dto.auth.response.UserResponse;
import com.project.fitness.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserResponse toResponse(User user) {
        return new UserResponse(user.getId(), user.getEmail(), user.getFirstName(), user.getLastName(), user.getRoles());
    }
}
