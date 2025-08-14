package com.namgrengaw.auth.server.application.configs.mapper;

import com.namgrengaw.auth.server.application.adapters.input.dtos.UserRolesDto;
import com.namgrengaw.auth.server.application.adapters.output.entities.UserEntity;
import com.namgrengaw.auth.server.application.configs.mapper.contract.DefaultMapper;
import com.namgrengaw.auth.server.application.logic.domains.*;

import java.util.stream.Collectors;

public class UserRolesMapping implements DefaultMapper<User, UserRolesDto, UserEntity> {

    private final RolesMapping rolesMapping = new RolesMapping();

    public User domainFromDto(UserRolesDto userRolesDto) {
        final User user = new User();
        user.setId(new Identifier(userRolesDto.getUserId()));
        user.setRoles(
                userRolesDto.getRoles()
                        .stream().map(rolesMapping::domainFromDto)
                        .toList()
        );
        return user;
    }

    public User domainFromEntity(UserEntity userEntity) {
        final User user = new User(
                new Identifier(userEntity.getId().toString()),
                new Name(userEntity.getName()),
                new Email(userEntity.getEmail()),
                new Password(userEntity.getPassword()),
                userEntity.getRoles()
                        .stream().map(rolesMapping::domainFromEntity)
                        .toList()
        );

        user.setRoles(
            userEntity.getRoles()
                .stream().map(rolesMapping::domainFromEntity)
                .toList());

        return user;
    }

    public UserRolesDto dtoFromDomain(User user) {
        return UserRolesDto.builder()
                .userId(user.getId())
                .roles(
                    user.getRoles()
                        .stream().map(rolesMapping::dtoFromDomain)
                        .toList()
                ).build();
    }

    public UserEntity entityFromDomain(User user) {
        return UserEntity.builder()
                .id(user.getRawId())
                .name(user.getName())
                .email(user.getEmail())
                .password(user.getPassword())
                .roles(user.getRoles()
                        .stream().map(rolesMapping::entityFromDomain)
                        .collect(Collectors.toSet()))
                .build();
    }

}
