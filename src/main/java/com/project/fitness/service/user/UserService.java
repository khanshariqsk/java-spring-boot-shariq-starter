package com.project.fitness.service.user;

import com.project.fitness.config.security.jwt.JwtProperties;
import com.project.fitness.config.security.jwt.JwtService;
import com.project.fitness.config.security.user.CustomUserDetails;
import com.project.fitness.constants.message.common.CommonErrorMessages;
import com.project.fitness.constants.message.user.UserMessages;
import com.project.fitness.dto.auth.request.LoginUserRequest;
import com.project.fitness.dto.auth.request.RegisterUserRequest;
import com.project.fitness.dto.auth.response.TokenUserResponse;
import com.project.fitness.dto.auth.response.UserResponse;
import com.project.fitness.entity.User;
import com.project.fitness.enums.auth.Role;
import com.project.fitness.enums.auth.TokenType;
import com.project.fitness.exception.ConflictException;
import com.project.fitness.exception.InvalidAuthenticationStateException;
import com.project.fitness.mapper.user.TokenMapper;
import com.project.fitness.mapper.user.UserMapper;
import com.project.fitness.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UserMapper userMapper;
    private final TokenMapper tokenMapper;
    private final JwtProperties jwtProperties;

    @Transactional
    public UserResponse register(RegisterUserRequest request) {

        userRepository.findByEmail(request.email()).ifPresent(user -> {
            throw new ConflictException(UserMessages.USER_ALREADY_EXISTS);
        });

        User user = new User(request.email(), request.firstName(), request.lastName(), passwordEncoder.encode(request.password()));

        user.getRoles().add(Role.USER);

        User createdUser = userRepository.save(user);
        return userMapper.toResponse(createdUser);
    }


    @Transactional(readOnly = true)
    public TokenUserResponse login(LoginUserRequest request) {
        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.email(),
                                request.password()
                        )
                );

        Object principal = authentication.getPrincipal();

        if (!(principal instanceof CustomUserDetails userDetails)) {
            throw new InvalidAuthenticationStateException(CommonErrorMessages.INVALID_AUTHENTICATION_PRINCIPAL);
        }

        String token = jwtService.generateToken(userDetails.getUser());

        return new TokenUserResponse(tokenMapper.toResponse(token, TokenType.BEARER, jwtProperties.getExpiration()), userMapper.toResponse(userDetails.getUser()));
    }
}
