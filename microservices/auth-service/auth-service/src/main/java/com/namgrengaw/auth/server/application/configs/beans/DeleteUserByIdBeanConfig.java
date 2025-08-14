package com.namgrengaw.auth.server.application.configs.beans;

import com.namgrengaw.auth.server.application.logic.ports.input.DeleteUserByIdInputGateway;
import com.namgrengaw.auth.server.application.logic.ports.output.DeleteUserByIdOutputGateway;
import com.namgrengaw.auth.server.application.logic.usecases.DeleteUserByIdUsecase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DeleteUserByIdBeanConfig {

    @Bean
    public DeleteUserByIdInputGateway deleteUserByIdInputGatewayBeanConfig(DeleteUserByIdOutputGateway deleteUserByIdOutputGateway) {
        return new DeleteUserByIdUsecase(deleteUserByIdOutputGateway);
    }

}
