package com.namgrengaw.auth.server.application.logic.ports.output;

import com.namgrengaw.auth.server.application.logic.domains.Authorization;
import com.namgrengaw.auth.server.application.logic.domains.User;

public interface LoginOutputGateway {
    Authorization login(User user);
}
