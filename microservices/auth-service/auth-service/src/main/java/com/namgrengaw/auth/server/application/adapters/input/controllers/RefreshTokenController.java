package com.namgrengaw.auth.server.application.adapters.input.controllers;

import com.namgrengaw.auth.server.application.adapters.input.dtos.AuthorizationDto;
import com.namgrengaw.auth.server.application.logic.domains.Authorization;
import com.namgrengaw.auth.server.application.logic.domains.TokenJwt;
import com.namgrengaw.auth.server.application.logic.ports.input.RefreshTokenInputGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/auth/refresh")
public class RefreshTokenController {

    private final RefreshTokenInputGateway refreshTokenInputGateway;

    public RefreshTokenController(RefreshTokenInputGateway refreshTokenInputGateway) {
        this.refreshTokenInputGateway = refreshTokenInputGateway;
    }

    @PostMapping
    public ResponseEntity<AuthorizationDto> refreshToken(@RequestBody AuthorizationDto authorizationDto) {
        final TokenJwt refreshToken = new TokenJwt(authorizationDto.getRefreshToken());
        final Authorization authorization = refreshTokenInputGateway.refreshToken(refreshToken);
        final AuthorizationDto response = new AuthorizationDto(
                authorization.getToken(), authorization.getRefreshToken()
        );
        return ResponseEntity.ok(response);
    }

}

