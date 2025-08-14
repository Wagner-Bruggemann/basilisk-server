package com.namgrengaw.auth.server.application.adapters.input.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class UserDto {

    private String id;
    private String name;
    private String email;
    private String password;

}
