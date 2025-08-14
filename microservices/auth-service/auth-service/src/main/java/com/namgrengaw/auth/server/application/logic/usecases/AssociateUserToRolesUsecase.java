package com.namgrengaw.auth.server.application.logic.usecases;

import com.namgrengaw.auth.server.application.logic.domains.User;
import com.namgrengaw.auth.server.application.logic.ports.input.AssociateUserToRolesInputGateway;
import com.namgrengaw.auth.server.application.logic.ports.output.AssociateUserToRolesOutputGateway;

public class AssociateUserToRolesUsecase implements AssociateUserToRolesInputGateway {

    private final AssociateUserToRolesOutputGateway associateUserToRolesOutputGateway;

    public AssociateUserToRolesUsecase(AssociateUserToRolesOutputGateway associateUserToRolesOutputGateway) {
        this.associateUserToRolesOutputGateway = associateUserToRolesOutputGateway;
    }

    @Override
    public User associateUserToRoles(User user) {
        return associateUserToRolesOutputGateway.associateUserToRoles(user);
    }

}
