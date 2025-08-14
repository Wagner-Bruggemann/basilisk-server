package com.namgrengaw.auth.server.application.adapters.output.services;

import com.namgrengaw.auth.server.application.adapters.output.entities.RoleEntity;
import com.namgrengaw.auth.server.application.adapters.output.entities.UserEntity;
import com.namgrengaw.auth.server.application.adapters.output.repositories.RoleRepository;
import com.namgrengaw.auth.server.application.adapters.output.repositories.UserRepository;
import com.namgrengaw.auth.server.application.configs.mapper.UserRolesMapping;
import com.namgrengaw.auth.server.application.logic.domains.User;
import com.namgrengaw.auth.server.application.logic.exceptions.NotFoundException;
import com.namgrengaw.auth.server.application.logic.ports.output.AssociateUserToRolesOutputGateway;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class AssociateUserToRolesService implements AssociateUserToRolesOutputGateway {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserRolesMapping userRolesMapping = new UserRolesMapping();

    public AssociateUserToRolesService(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    public User associateUserToRoles(User user) {
        final UserEntity foundUser =  userRepository.findById(
                user.getRawId()
        ).orElseThrow(
                () -> new NotFoundException("The user was not found!")
        );
        final Set<RoleEntity> foundRoles = user.getRoles()
                .stream().map(role -> roleRepository.findById(role.getId().getUUID())
                        .orElseThrow(() -> new NotFoundException("The role with id " + role.getId() + " was not found!")))
                .collect(Collectors.toSet());

        foundUser.setRoles(foundRoles);

        final UserEntity persistedUser = userRepository.save(foundUser);

        return userRolesMapping.domainFromEntity(persistedUser);
    }

}
