package com.namgrengaw.auth.server.application.configs.beans;

import com.namgrengaw.auth.server.application.logic.ports.input.RegisterInputGateway;
import com.namgrengaw.auth.server.application.logic.ports.output.RegisterOutputGateway;
import com.namgrengaw.auth.server.application.logic.usecases.RegisterUsecase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RegisterBeanConfig {

    @Bean
    public RegisterInputGateway registerInputGatewayBeanConfig(RegisterOutputGateway registerOutputGateway) {
        return new RegisterUsecase(registerOutputGateway);
    }


}
