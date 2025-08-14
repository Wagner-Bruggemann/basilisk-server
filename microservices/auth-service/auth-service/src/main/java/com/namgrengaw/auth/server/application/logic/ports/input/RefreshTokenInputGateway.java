package com.namgrengaw.auth.server.application.logic.ports.input;

import com.namgrengaw.auth.server.application.logic.domains.Authorization;
import com.namgrengaw.auth.server.application.logic.domains.TokenJwt;

public interface RefreshTokenInputGateway {

    Authorization refreshToken(TokenJwt token);

}
