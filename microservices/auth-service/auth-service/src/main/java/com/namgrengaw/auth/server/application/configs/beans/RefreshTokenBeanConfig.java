package com.namgrengaw.auth.server.application.configs.beans;

import com.namgrengaw.auth.server.application.logic.ports.input.RefreshTokenInputGateway;
import com.namgrengaw.auth.server.application.logic.ports.output.RefreshTokenOutputGateway;
import com.namgrengaw.auth.server.application.logic.usecases.RefreshTokenUsecase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RefreshTokenBeanConfig {

    @Bean
    public RefreshTokenInputGateway refreshTokenInputGatewayBeanConfig(RefreshTokenOutputGateway refreshTokenOutputGateway) {
        return new RefreshTokenUsecase(refreshTokenOutputGateway);
    }

}
