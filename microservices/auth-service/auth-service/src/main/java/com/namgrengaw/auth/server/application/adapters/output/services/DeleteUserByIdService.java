package com.namgrengaw.auth.server.application.adapters.output.services;

import com.namgrengaw.auth.server.application.adapters.output.entities.UserEntity;
import com.namgrengaw.auth.server.application.adapters.output.repositories.UserRepository;
import com.namgrengaw.auth.server.application.configs.mapper.UserMapping;
import com.namgrengaw.auth.server.application.logic.domains.Identifier;
import com.namgrengaw.auth.server.application.logic.domains.User;
import com.namgrengaw.auth.server.application.logic.exceptions.NotFoundException;
import com.namgrengaw.auth.server.application.logic.ports.output.DeleteUserByIdOutputGateway;
import org.springframework.stereotype.Service;

@Service
public class DeleteUserByIdService implements DeleteUserByIdOutputGateway {

    private final UserRepository userRepository;
    private final UserMapping userMapping;

    public DeleteUserByIdService(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.userMapping = new UserMapping();
    }

    @Override
    public User deleteUserById(Identifier id) {
        UserEntity foundUser = userRepository.findById(id.getUUID())
                .orElseThrow(() -> new NotFoundException("User with id " + id.getValue() + " not found!"));
        userRepository.deleteById(id.getUUID());
        return userMapping.domainFromEntity(foundUser);
    }
}
