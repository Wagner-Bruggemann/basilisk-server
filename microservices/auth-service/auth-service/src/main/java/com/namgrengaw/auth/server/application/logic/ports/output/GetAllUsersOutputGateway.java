package com.namgrengaw.auth.server.application.logic.ports.output;

import com.namgrengaw.auth.server.application.logic.domains.User;

import java.util.List;

public interface GetAllUsersOutputGateway {
    List<User> getAllUsers();
}
