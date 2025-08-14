package com.namgrengaw.auth.server.application.adapters.input.controllers;

import com.namgrengaw.auth.server.application.adapters.input.dtos.UserDto;
import com.namgrengaw.auth.server.application.configs.mapper.UserMapping;
import com.namgrengaw.auth.server.application.logic.domains.User;
import com.namgrengaw.auth.server.application.logic.ports.input.RegisterInputGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/auth/register")
public class RegisterController {

    private final RegisterInputGateway registerInputGateway;
    private final UserMapping userMapping = new UserMapping();

    public RegisterController(RegisterInputGateway registerInputGateway) {
        this.registerInputGateway = registerInputGateway;
    }

    @PostMapping
    public ResponseEntity<Void> register(@RequestBody UserDto userDto) {
        final User user = registerInputGateway.register(userMapping.domainFromDto(userDto));
        return ResponseEntity.ok().build();
    }

}
