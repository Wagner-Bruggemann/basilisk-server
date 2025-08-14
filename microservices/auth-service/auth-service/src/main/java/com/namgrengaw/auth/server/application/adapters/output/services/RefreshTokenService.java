package com.namgrengaw.auth.server.application.adapters.output.services;

import com.namgrengaw.auth.server.application.adapters.output.repositories.UserRepository;
import com.namgrengaw.auth.server.application.logic.domains.Authorization;
import com.namgrengaw.auth.server.application.logic.domains.TokenJwt;
import com.namgrengaw.auth.server.application.logic.ports.output.RefreshTokenOutputGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class RefreshTokenService implements RefreshTokenOutputGateway {

    @Autowired private UserRepository repository;
    @Autowired private AuthenticationManager authenticationManager;
    @Autowired private JwtService jwtService;
    @Autowired private CustomUserDetailsService userDetailsService;

    @Override
    public Authorization refreshToken(TokenJwt token) {
        final String tokenValue= token.getValue();
        boolean isValidRefreshToken = jwtService.isTokenValid(tokenValue);
        boolean hasRefreshTokenExpired = jwtService.isTokenExpired(tokenValue);

        if(!isValidRefreshToken || hasRefreshTokenExpired) {
            throw new SecurityException("The refresh token is invalid!");
        }

        final String username = jwtService.extractUsername(tokenValue);
        final UserDetails userDetails = userDetailsService.loadUserByUsername(username);
        final String authToken = jwtService.generateToken(userDetails);
        final String refreshedToken = jwtService.generateRefreshToken(userDetails);
        return new Authorization(authToken, refreshedToken);
    }
}
