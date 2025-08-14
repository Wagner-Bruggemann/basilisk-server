package com.namgrengaw.auth.server.application.configs.beans;

import com.namgrengaw.auth.server.application.logic.ports.input.AssociateUserToRolesInputGateway;
import com.namgrengaw.auth.server.application.logic.ports.output.AssociateUserToRolesOutputGateway;
import com.namgrengaw.auth.server.application.logic.usecases.AssociateUserToRolesUsecase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AssociateUserToRolesBeanConfig {

    @Bean
    public AssociateUserToRolesInputGateway associateUserToRolesInputGatewayBeanConfig(AssociateUserToRolesOutputGateway associateUserToRolesOutputGateway) {
        return new AssociateUserToRolesUsecase(associateUserToRolesOutputGateway);
    }

}
