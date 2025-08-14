package com.namgrengaw.auth.server.application.logic.ports.input;

import com.namgrengaw.auth.server.application.logic.domains.User;

import java.util.List;

public interface GetAllUsersInputGateway {
    List<User> getAllUsers();
}
