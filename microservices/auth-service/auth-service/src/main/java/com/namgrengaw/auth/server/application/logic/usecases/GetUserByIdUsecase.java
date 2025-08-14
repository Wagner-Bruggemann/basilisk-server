package com.namgrengaw.auth.server.application.logic.usecases;

import com.namgrengaw.auth.server.application.logic.domains.Identifier;
import com.namgrengaw.auth.server.application.logic.domains.User;
import com.namgrengaw.auth.server.application.logic.ports.input.GetUserByIdInputGateway;
import com.namgrengaw.auth.server.application.logic.ports.output.GetUserByIdOutputGateway;

public class GetUserByIdUsecase implements GetUserByIdInputGateway {

    private final GetUserByIdOutputGateway getUserByIdOutputGateway;

    public GetUserByIdUsecase(GetUserByIdOutputGateway getUserByIdOutputGateway) {
        this.getUserByIdOutputGateway = getUserByIdOutputGateway;
    }

    @Override
    public User getUserById(Identifier id) {
        User user = getUserByIdOutputGateway.getUserById(id);
        user.setPassword(null);
        return user;
    }
}
