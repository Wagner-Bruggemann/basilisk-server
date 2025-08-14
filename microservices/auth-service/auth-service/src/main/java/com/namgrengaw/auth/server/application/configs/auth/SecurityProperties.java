package com.namgrengaw.auth.server.application.configs.auth;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "basilisk.security")
public class SecurityProperties {

    private String secret = "t34c3s";
    private Long tokenExpirationInHours = 3L;
    private Long refreshTokenExpirationInHours = 10L;

}
