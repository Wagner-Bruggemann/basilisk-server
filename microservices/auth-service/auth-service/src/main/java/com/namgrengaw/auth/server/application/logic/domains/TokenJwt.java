package com.namgrengaw.auth.server.application.logic.domains;

import com.namgrengaw.auth.server.application.logic.exceptions.InvalidObjectException;

public class TokenJwt {

    private String token;

    public TokenJwt(String token) {
        guardFunction(token);
        this.token = token;
    }

    public String getValue() {
        return token;
    }

    public void update(String token) {
        guardFunction(token);
        this.token = token;
    }

    public void guardFunction(String token) {
        if(isObjectInvalid(token)) throw new InvalidObjectException("The token cannot be null, empty or blank!");
        final String regexForValidJWT = "^[A-Za-z0-9_-]+\\.[A-Za-z0-9_-]+\\.[A-Za-z0-9_-]+$";
        boolean isValidToken = token.matches(regexForValidJWT);

        if(!isValidToken) throw new InvalidObjectException("This is not a valid JWT Token!");
    }

    private boolean isObjectInvalid(String token) {
        return token == null || token.isBlank();
    }
}
