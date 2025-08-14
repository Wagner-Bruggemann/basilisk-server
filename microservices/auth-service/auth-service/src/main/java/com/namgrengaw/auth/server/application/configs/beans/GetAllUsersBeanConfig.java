package com.namgrengaw.auth.server.application.configs.beans;

import com.namgrengaw.auth.server.application.logic.ports.input.GetAllUsersInputGateway;
import com.namgrengaw.auth.server.application.logic.ports.output.GetAllUsersOutputGateway;
import com.namgrengaw.auth.server.application.logic.usecases.GetAllUsersUsecase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GetAllUsersBeanConfig {

    @Bean
    public GetAllUsersInputGateway getAllUsersInputGatewayBeanConfig(GetAllUsersOutputGateway getAllUsersOutputGateway) {
        return new GetAllUsersUsecase(getAllUsersOutputGateway);
    }

}
