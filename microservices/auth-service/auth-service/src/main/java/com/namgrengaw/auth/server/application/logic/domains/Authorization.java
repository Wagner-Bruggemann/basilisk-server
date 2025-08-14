package com.namgrengaw.auth.server.application.logic.domains;

import com.namgrengaw.auth.server.application.logic.exceptions.InvalidObjectException;

public class Authorization {

    private final TokenJwt token;
    private final TokenJwt refreshToken;

    public Authorization(String token, String refreshToken) {
        guardFunction(token, refreshToken);
        this.token = new TokenJwt(token);
        this.refreshToken = new TokenJwt(refreshToken);
    }

    private void guardFunction(String token, String refreshToken) {
        if(token == null || refreshToken == null)
            throw new InvalidObjectException("Either the token or refresh token was null!");
    }

    public String getToken() {
        return token.getValue();
    }

    public String getRefreshToken() {
        return refreshToken.getValue();
    }
}
