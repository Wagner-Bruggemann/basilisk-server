package com.namgrengaw.auth.server.application.adapters.input.controllers;

import com.namgrengaw.auth.server.application.adapters.input.dtos.UserDto;
import com.namgrengaw.auth.server.application.configs.mapper.UserMapping;
import com.namgrengaw.auth.server.application.logic.domains.Identifier;
import com.namgrengaw.auth.server.application.logic.domains.User;
import com.namgrengaw.auth.server.application.logic.ports.input.GetUserByIdInputGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/admin/user")
public class GetUserByIdController {

    private final GetUserByIdInputGateway inputGateway;
    private final UserMapping userMapping;

    public GetUserByIdController(GetUserByIdInputGateway inputGateway) {
        this.inputGateway = inputGateway;
        userMapping = new UserMapping();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getAllUsers(@PathVariable String id) {
        final Identifier identifier = new Identifier(id);
        final User user = inputGateway.getUserById(identifier);
        final UserDto response = userMapping.dtoFromDomain(user);
        return ResponseEntity.ok(response);
    }

}
