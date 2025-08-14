package com.namgrengaw.auth.server.application.logic.ports.output;

import com.namgrengaw.auth.server.application.logic.domains.Identifier;
import com.namgrengaw.auth.server.application.logic.domains.User;

public interface DeleteUserByIdOutputGateway {
    User deleteUserById(Identifier id);
}
