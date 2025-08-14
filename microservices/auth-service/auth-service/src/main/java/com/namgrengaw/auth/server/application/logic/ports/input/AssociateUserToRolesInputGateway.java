package com.namgrengaw.auth.server.application.logic.ports.input;

import com.namgrengaw.auth.server.application.logic.domains.User;

public interface AssociateUserToRolesInputGateway {

    User associateUserToRoles(User user);

}
