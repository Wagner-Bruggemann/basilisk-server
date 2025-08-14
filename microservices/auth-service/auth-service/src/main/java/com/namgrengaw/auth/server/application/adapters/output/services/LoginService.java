package com.namgrengaw.auth.server.application.adapters.output.services;

import com.namgrengaw.auth.server.application.adapters.output.repositories.UserRepository;
import com.namgrengaw.auth.server.application.logic.domains.Authorization;
import com.namgrengaw.auth.server.application.logic.domains.User;
import com.namgrengaw.auth.server.application.logic.ports.output.LoginOutputGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class LoginService implements LoginOutputGateway {

    @Autowired private UserRepository repository;
    @Autowired private AuthenticationManager authenticationManager;
    @Autowired private JwtService jwtService;

    @Override
    public Authorization login(User user) {
        final String email = user.getEmail();
        final String password = user.getPassword();
        final Authentication auth = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(email, password)
        );
        final String token = jwtService.generateToken((UserDetails) auth.getPrincipal());
        final String refreshToken = jwtService.generateRefreshToken((UserDetails) auth.getPrincipal());
        return new Authorization(token, refreshToken);
    }

}
