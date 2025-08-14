package com.namgrengaw.auth.server.application.logic.usecases;

import com.namgrengaw.auth.server.application.logic.domains.Authorization;
import com.namgrengaw.auth.server.application.logic.domains.TokenJwt;
import com.namgrengaw.auth.server.application.logic.ports.input.RefreshTokenInputGateway;
import com.namgrengaw.auth.server.application.logic.ports.output.RefreshTokenOutputGateway;

public class RefreshTokenUsecase implements RefreshTokenInputGateway {

    private final RefreshTokenOutputGateway refreshTokenOutputGateway;

    public RefreshTokenUsecase(RefreshTokenOutputGateway refreshTokenOutputGateway) {
        this.refreshTokenOutputGateway = refreshTokenOutputGateway;
    }

    @Override
    public Authorization refreshToken(TokenJwt token) {
        return refreshTokenOutputGateway.refreshToken(token);
    }
}
