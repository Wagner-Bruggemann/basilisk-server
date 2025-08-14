package com.namgrengaw.auth.server.application.adapters.output.services;

import com.namgrengaw.auth.server.application.adapters.output.entities.UserEntity;
import com.namgrengaw.auth.server.application.adapters.output.repositories.UserRepository;
import com.namgrengaw.auth.server.application.configs.mapper.UserMapping;
import com.namgrengaw.auth.server.application.logic.domains.User;
import com.namgrengaw.auth.server.application.logic.ports.output.GetAllUsersOutputGateway;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetAllUsersService implements GetAllUsersOutputGateway {

    private final UserRepository userRepository;
    private final UserMapping userMapping;

    public GetAllUsersService(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.userMapping = new UserMapping();
    }

    @Override
    public List<User> getAllUsers() {
        List<UserEntity> foundUsers = userRepository.findAll();
        return foundUsers.stream().map(userMapping::domainFromEntity).toList();
    }
}
