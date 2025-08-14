package com.namgrengaw.auth.server.application.adapters.input.dtos;

import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserRolesDto {

    private String userId;
    private List<RoleDto> roles;

}
