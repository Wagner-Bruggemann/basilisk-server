package com.namgrengaw.auth.server.application.logic.usecases;

import com.namgrengaw.auth.server.application.logic.domains.User;
import com.namgrengaw.auth.server.application.logic.ports.input.GetAllUsersInputGateway;
import com.namgrengaw.auth.server.application.logic.ports.output.GetAllUsersOutputGateway;

import java.util.List;

public class GetAllUsersUsecase implements GetAllUsersInputGateway {

    private final GetAllUsersOutputGateway getAllUsersOutputGateway;

    public GetAllUsersUsecase(GetAllUsersOutputGateway getAllUsersOutputGateway) {
        this.getAllUsersOutputGateway = getAllUsersOutputGateway;
    }

    @Override
    public List<User> getAllUsers() {
        List<User> users = getAllUsersOutputGateway.getAllUsers();
        users.forEach(user -> user.setPassword(null));
        return users;
    }
}
