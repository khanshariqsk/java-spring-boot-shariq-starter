package com.project.fitness.config.security.jwt;

import com.project.fitness.config.security.principal.CurrentUserPrincipal;
import com.project.fitness.enums.auth.TokenType;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {

        String header = request.getHeader("Authorization");
        String bearerType = TokenType.BEARER.getValue() + " ";

        if (header == null || !header.startsWith(bearerType)) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = header.substring(bearerType.length());

        try {
            Claims claims = jwtService.getClaims(token);

            String userId = claims.getSubject();
            String email = claims.get("email", String.class);
            Object rawRoles = claims.get("roles");

            List<String> roles = rawRoles == null
                    ? List.of()
                    : ((List<?>) rawRoles).stream()
                    .map(String::valueOf)
                    .toList();

            List<SimpleGrantedAuthority> authorities =
                    roles.stream()
                            .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
                            .toList();

            CurrentUserPrincipal principal =
                    new CurrentUserPrincipal(userId, email, roles);

            UsernamePasswordAuthenticationToken auth =
                    new UsernamePasswordAuthenticationToken(
                            principal,
                            null,
                            authorities
                    );

            SecurityContextHolder.getContext().setAuthentication(auth);

        } catch (JwtException ex) {
            SecurityContextHolder.clearContext();
        }

        filterChain.doFilter(request, response);
    }
}