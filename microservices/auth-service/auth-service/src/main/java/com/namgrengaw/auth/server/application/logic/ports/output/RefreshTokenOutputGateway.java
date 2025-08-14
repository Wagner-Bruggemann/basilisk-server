package com.namgrengaw.auth.server.application.logic.ports.output;

import com.namgrengaw.auth.server.application.adapters.input.dtos.AuthorizationDto;
import com.namgrengaw.auth.server.application.logic.domains.Authorization;
import com.namgrengaw.auth.server.application.logic.domains.TokenJwt;

public interface RefreshTokenOutputGateway {

    Authorization refreshToken(TokenJwt token);

}
