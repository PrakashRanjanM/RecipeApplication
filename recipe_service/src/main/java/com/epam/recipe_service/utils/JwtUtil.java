package com.epam.recipe_service.utils;


import com.epam.recipe_service.service.CustomUserDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Objects;


@Component
@RequiredArgsConstructor
public class JwtUtil {

    public String getUserName(Jwt jwtToken){
        return jwtToken.getSubject();
    }

    public boolean isTokenValid(Jwt jwtToken, UserDetails userDetails){
        final String userName = getUserName(jwtToken);
        boolean isTokenExpired = isExpiredToken(jwtToken);
        boolean isValidUser = userName.equals(userDetails.getUsername());
        return !isTokenExpired && isValidUser;
    }

    private boolean  isExpiredToken(Jwt jwtToken){
        return Objects.requireNonNull(jwtToken.getExpiresAt()).isBefore(Instant.now());
    }

    private final CustomUserDetailsService customUserDetailsService;

    public UserDetails userDetails(String username){
        return customUserDetailsService.loadUserByUsername(username);
    }
}
