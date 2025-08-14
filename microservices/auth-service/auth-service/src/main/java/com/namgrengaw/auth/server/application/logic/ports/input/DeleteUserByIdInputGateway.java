package com.namgrengaw.auth.server.application.logic.ports.input;

import com.namgrengaw.auth.server.application.logic.domains.Identifier;
import com.namgrengaw.auth.server.application.logic.domains.User;

public interface DeleteUserByIdInputGateway {
    User deleteUserById(Identifier id);
}
