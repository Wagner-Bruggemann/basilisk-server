package com.namgrengaw.auth.server.application.configs.beans;

import com.namgrengaw.auth.server.application.logic.ports.input.GetUserByIdInputGateway;
import com.namgrengaw.auth.server.application.logic.ports.output.GetUserByIdOutputGateway;
import com.namgrengaw.auth.server.application.logic.usecases.GetUserByIdUsecase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GetUserByIdBeanConfig {

    @Bean
    public GetUserByIdInputGateway GetUserByIdInputGatewayBeanConfig(GetUserByIdOutputGateway getUserByIdOutputGateway) {
        return new GetUserByIdUsecase(getUserByIdOutputGateway);
    }

}
