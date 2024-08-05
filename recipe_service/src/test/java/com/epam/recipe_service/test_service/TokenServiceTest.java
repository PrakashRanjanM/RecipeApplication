package com.epam.recipe_service.test_service;


import com.epam.recipe_service.service.TokenService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;



import static org.mockito.ArgumentMatchers.any;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mock;

@ExtendWith(MockitoExtension.class)
class TokenServiceTest {

    @Mock
    private JwtEncoder jwtEncoder;

    @InjectMocks
    private TokenService tokenService;

    @BeforeEach
    void setUp() {
        String encodedToken = "encoded.jwt.token";
        Jwt jwt = mock(Jwt.class);
        given(jwt.getTokenValue()).willReturn(encodedToken);

        given(jwtEncoder.encode(any(JwtEncoderParameters.class))).willReturn(jwt);
    }

    @Test
    void generateToken_ReturnsValidToken_ForAuthenticatedUser() {
        String username = "user";
        Authentication authentication = mock(Authentication.class);
        given(authentication.getName()).willReturn(username);

        String token = tokenService.generateToken(authentication);

        assertTrue(token.startsWith("encoded.jwt.token"), "The returned token should start with the encoded JWT token value.");
    }
}