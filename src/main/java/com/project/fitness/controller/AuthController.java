package com.project.fitness.controller;

import com.project.fitness.constants.api.AuthPaths;
import com.project.fitness.constants.message.user.UserMessages;
import com.project.fitness.dto.auth.request.LoginUserRequest;
import com.project.fitness.dto.auth.request.RegisterUserRequest;
import com.project.fitness.dto.auth.response.TokenUserResponse;
import com.project.fitness.dto.auth.response.UserResponse;
import com.project.fitness.dto.common.ApiResponse;
import com.project.fitness.service.user.UserService;
import com.project.fitness.util.ApiResponseUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping(AuthPaths.BASE)
public class AuthController extends ApiResponseUtil {

    private final UserService userService;

    @PostMapping(AuthPaths.REGISTER)
    public ResponseEntity<ApiResponse<UserResponse>> create(@Valid @RequestBody RegisterUserRequest request) {
        UserResponse user = userService.register(request);
        return created(UserMessages.USER_CREATED, user);
    }

    @PostMapping(AuthPaths.LOGIN)
    public ResponseEntity<ApiResponse<TokenUserResponse>> login(@Valid @RequestBody LoginUserRequest request) {
        TokenUserResponse tokenUser = userService.login(request);
        return ok(UserMessages.USER_LOGGED_IN_SUCCESSFULLY, tokenUser);
    }
}
