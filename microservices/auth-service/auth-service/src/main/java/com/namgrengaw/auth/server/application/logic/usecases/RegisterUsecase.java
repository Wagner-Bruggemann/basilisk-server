package com.namgrengaw.auth.server.application.logic.usecases;

import com.namgrengaw.auth.server.application.logic.domains.User;
import com.namgrengaw.auth.server.application.logic.ports.input.RegisterInputGateway;
import com.namgrengaw.auth.server.application.logic.ports.output.RegisterOutputGateway;

public class RegisterUsecase implements RegisterInputGateway {

    private final RegisterOutputGateway registerOutputGateway;

    public RegisterUsecase(RegisterOutputGateway registerOutputGateway) {
        this.registerOutputGateway = registerOutputGateway;
    }

    @Override
    public User register(User user) {
        return registerOutputGateway.register(user);
    }

}
