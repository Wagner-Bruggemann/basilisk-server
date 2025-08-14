package com.namgrengaw.auth.server.application.adapters.input.controllers;

import com.namgrengaw.auth.server.application.adapters.input.dtos.AuthorizationDto;
import com.namgrengaw.auth.server.application.adapters.input.dtos.LoginRequestDto;
import com.namgrengaw.auth.server.application.logic.domains.Authorization;
import com.namgrengaw.auth.server.application.logic.domains.Email;
import com.namgrengaw.auth.server.application.logic.domains.Password;
import com.namgrengaw.auth.server.application.logic.domains.User;
import com.namgrengaw.auth.server.application.logic.ports.input.LoginInputGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/auth/login")
public class LoginController {

    private final LoginInputGateway loginInputGateway;

    public LoginController(LoginInputGateway loginInputGateway) {
        this.loginInputGateway = loginInputGateway;
    }

    @PostMapping
    public ResponseEntity<AuthorizationDto> login(@RequestBody LoginRequestDto loginRequestDto) {
        final Email email = new Email(loginRequestDto.getUsername());
        final Password password = new Password(loginRequestDto.getPassword());
        final User user = new User(email, password);
        final Authorization authorization = loginInputGateway.login(user);
        final AuthorizationDto response = new AuthorizationDto(authorization.getToken(), authorization.getRefreshToken());
        return ResponseEntity.ok(response);
    }

}
