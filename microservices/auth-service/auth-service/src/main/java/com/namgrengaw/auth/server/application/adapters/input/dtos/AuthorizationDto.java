package com.namgrengaw.auth.server.application.adapters.input.dtos;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AuthorizationDto {

    private String token;
    private String refreshToken;

}
