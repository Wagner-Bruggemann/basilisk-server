package com.namgrengaw.auth.server.application.configs.beans;

import com.namgrengaw.auth.server.application.logic.ports.input.LoginInputGateway;
import com.namgrengaw.auth.server.application.logic.ports.output.LoginOutputGateway;
import com.namgrengaw.auth.server.application.logic.usecases.LoginUsecase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LoginBeanConfig {

    @Bean
    public LoginInputGateway loginInputGatewayBeanConfig(LoginOutputGateway loginOutputGateway) {
        return new LoginUsecase(loginOutputGateway);
    }

}
