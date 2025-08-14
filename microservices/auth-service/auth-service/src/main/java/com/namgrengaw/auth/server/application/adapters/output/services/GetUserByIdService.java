package com.namgrengaw.auth.server.application.adapters.output.services;

import com.namgrengaw.auth.server.application.adapters.output.entities.UserEntity;
import com.namgrengaw.auth.server.application.adapters.output.repositories.UserRepository;
import com.namgrengaw.auth.server.application.configs.mapper.UserMapping;
import com.namgrengaw.auth.server.application.logic.domains.Identifier;
import com.namgrengaw.auth.server.application.logic.domains.User;
import com.namgrengaw.auth.server.application.logic.exceptions.NotFoundException;
import com.namgrengaw.auth.server.application.logic.ports.output.GetUserByIdOutputGateway;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class GetUserByIdService implements GetUserByIdOutputGateway {

    private final UserRepository repository;
    private final UserMapping userMapping;

    public GetUserByIdService(UserRepository repository) {
        this.repository = repository;
        this.userMapping = new UserMapping();
    }

    @Override
    public User getUserById(Identifier id) {
        UserEntity foundUser = repository.findById(id.getUUID())
                .orElseThrow(() -> new NotFoundException(
                        "The user by the identifier " + id.getValue() + "was not found!"
                ));
        return userMapping.domainFromEntity(foundUser);
    }
}
