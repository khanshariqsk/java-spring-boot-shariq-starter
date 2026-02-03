package com.project.fitness.config.security.user;

import com.project.fitness.constants.message.common.CommonErrorMessages;
import com.project.fitness.entity.User;
import com.project.fitness.repository.UserRepository;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    @NonNull
    public UserDetails loadUserByUsername(@NonNull String email)
            throws UsernameNotFoundException {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException(CommonErrorMessages.INVALID_CREDENTIALS));

        return new CustomUserDetails(user);
    }
}
