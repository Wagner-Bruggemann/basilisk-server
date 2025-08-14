package com.namgrengaw.auth.server.application.adapters.input.controllers;

import com.namgrengaw.auth.server.application.adapters.input.dtos.UserRolesDto;
import com.namgrengaw.auth.server.application.configs.mapper.UserRolesMapping;
import com.namgrengaw.auth.server.application.logic.ports.input.AssociateUserToRolesInputGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/manager/user/associate/roles")
public class AssociateUserToRolesController {

    private final AssociateUserToRolesInputGateway associateUserToRolesInputGateway;
    private final UserRolesMapping userRolesMapping = new UserRolesMapping();

    public AssociateUserToRolesController(AssociateUserToRolesInputGateway associateUserToRolesInputGateway) {
        this.associateUserToRolesInputGateway = associateUserToRolesInputGateway;
    }

    @PostMapping
    public ResponseEntity<UserRolesDto> associateUserToRoles(@RequestBody UserRolesDto userRolesDto) {
        final UserRolesDto response = userRolesMapping.dtoFromDomain(
                associateUserToRolesInputGateway.associateUserToRoles(userRolesMapping.domainFromDto(userRolesDto))
        );
        return ResponseEntity.ok(response);
    }

}
