package com.namgrengaw.auth.server.application.logic.usecases;

import com.namgrengaw.auth.server.application.logic.domains.Authorization;
import com.namgrengaw.auth.server.application.logic.domains.User;
import com.namgrengaw.auth.server.application.logic.ports.input.LoginInputGateway;
import com.namgrengaw.auth.server.application.logic.ports.output.LoginOutputGateway;

public class LoginUsecase implements LoginInputGateway {

    private final LoginOutputGateway loginOutputGateway;

    public LoginUsecase(LoginOutputGateway loginOutputGateway) {
        this.loginOutputGateway = loginOutputGateway;
    }

    @Override
    public Authorization login(User user) {
        return loginOutputGateway.login(user);
    }

}
