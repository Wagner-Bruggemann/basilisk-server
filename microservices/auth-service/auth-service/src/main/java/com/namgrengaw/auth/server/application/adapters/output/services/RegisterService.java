package com.namgrengaw.auth.server.application.adapters.output.services;

import com.namgrengaw.auth.server.application.adapters.output.entities.UserEntity;
import com.namgrengaw.auth.server.application.adapters.output.repositories.UserRepository;
import com.namgrengaw.auth.server.application.configs.mapper.UserMapping;
import com.namgrengaw.auth.server.application.logic.domains.User;
import com.namgrengaw.auth.server.application.logic.ports.output.RegisterOutputGateway;
import org.springframework.stereotype.Service;

@Service
public class RegisterService implements RegisterOutputGateway {

    private final UserRepository userRepository;
    private final UserMapping userMapping = new UserMapping();

    public RegisterService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User register(User user) {
        UserEntity entity = userRepository.save(userMapping.entityFromDomain(user));
        return userMapping.domainFromEntity(entity);
    }

}
