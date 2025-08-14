package com.namgrengaw.auth.server.application.logic.usecases;

import com.namgrengaw.auth.server.application.logic.domains.Identifier;
import com.namgrengaw.auth.server.application.logic.domains.User;
import com.namgrengaw.auth.server.application.logic.ports.input.DeleteUserByIdInputGateway;
import com.namgrengaw.auth.server.application.logic.ports.output.DeleteUserByIdOutputGateway;

public class DeleteUserByIdUsecase implements DeleteUserByIdInputGateway {

    private final DeleteUserByIdOutputGateway deleteUserByIdOutputGateway;

    public DeleteUserByIdUsecase(DeleteUserByIdOutputGateway deleteUserByIdOutputGateway) {
        this.deleteUserByIdOutputGateway = deleteUserByIdOutputGateway;
    }

    @Override
    public User deleteUserById(Identifier id) {
        User user = deleteUserByIdOutputGateway.deleteUserById(id);
        user.setPassword(null);
        return user;
    }
}
