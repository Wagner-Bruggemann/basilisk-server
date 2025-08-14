package com.namgrengaw.auth.server.application.logic.ports.output;

import com.namgrengaw.auth.server.application.logic.domains.User;

public interface RegisterOutputGateway {

    User register(User user);

}
