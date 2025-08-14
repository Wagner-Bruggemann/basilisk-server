package com.namgrengaw.auth.server.application.adapters.input.controllers;

import com.namgrengaw.auth.server.application.adapters.input.dtos.UserDto;
import com.namgrengaw.auth.server.application.configs.mapper.UserMapping;
import com.namgrengaw.auth.server.application.logic.domains.Identifier;
import com.namgrengaw.auth.server.application.logic.domains.User;
import com.namgrengaw.auth.server.application.logic.ports.input.DeleteUserByIdInputGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/admin/user")
public class DeleteUserByIdController {

    private final DeleteUserByIdInputGateway deleteUserByIdInputGateway;
    private final UserMapping userMapping;

    public DeleteUserByIdController(DeleteUserByIdInputGateway deleteUserByIdInputGateway) {
        this.deleteUserByIdInputGateway = deleteUserByIdInputGateway;
        this.userMapping = new UserMapping();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(@PathVariable String id) {
        final Identifier identifier = new Identifier(id);
        final User deletedUser = deleteUserByIdInputGateway.deleteUserById(identifier);
        final UserDto response = userMapping.dtoFromDomain(deletedUser);
        return ResponseEntity.ok(response);
    }

}
