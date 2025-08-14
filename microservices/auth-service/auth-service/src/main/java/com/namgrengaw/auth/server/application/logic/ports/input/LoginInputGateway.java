package com.namgrengaw.auth.server.application.logic.ports.input;

import com.namgrengaw.auth.server.application.logic.domains.Authorization;
import com.namgrengaw.auth.server.application.logic.domains.User;

public interface LoginInputGateway {
    Authorization login(User user);
}
