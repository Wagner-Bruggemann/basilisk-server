package com.namgrengaw.auth.server.application.adapters.input.controllers;

import com.namgrengaw.auth.server.application.adapters.input.dtos.UserDto;
import com.namgrengaw.auth.server.application.configs.mapper.UserMapping;
import com.namgrengaw.auth.server.application.logic.domains.User;
import com.namgrengaw.auth.server.application.logic.ports.input.GetAllUsersInputGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/v1/admin/user")
public class GetAllUsersController {

    private final GetAllUsersInputGateway inputGateway;
    private final UserMapping userMapping;

    public GetAllUsersController(GetAllUsersInputGateway inputGateway) {
        this.inputGateway = inputGateway;
        userMapping = new UserMapping();
    }

    @GetMapping
    public ResponseEntity<List<UserDto>> getAllUsers() {
        List<User> users = inputGateway.getAllUsers();
        List<UserDto> response = users.stream().map(userMapping::dtoFromDomain).toList();
        return ResponseEntity.ok(response);
    }

}
