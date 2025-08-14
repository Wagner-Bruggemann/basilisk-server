package com.namgrengaw.auth.server.application.configs.mapper;

import com.namgrengaw.auth.server.application.adapters.input.dtos.UserDto;
import com.namgrengaw.auth.server.application.adapters.output.entities.UserEntity;
import com.namgrengaw.auth.server.application.configs.mapper.contract.DefaultMapper;
import com.namgrengaw.auth.server.application.logic.domains.*;

public class UserMapping implements DefaultMapper<User, UserDto, UserEntity> {

    public User domainFromDto(UserDto userDto) {
        return new User(
                new Identifier(userDto.getId()),
                new Name(userDto.getName()),
                new Email(userDto.getEmail()),
                new Password(userDto.getPassword())
        );
    }

    public User domainFromEntity(UserEntity userEntity) {
        return new User(
                new Identifier(userEntity.getId().toString()),
                new Name(userEntity.getName()),
                new Email(userEntity.getEmail()),
                new Password(userEntity.getPassword())
        );
    }

    public UserDto dtoFromDomain(User user) {
        return UserDto.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .password(user.getPassword())
                .build();
    }

    public UserEntity entityFromDomain(User user) {
        return UserEntity.builder()
                .id(user.getRawId())
                .name(user.getName())
                .email(user.getEmail())
                .password(user.getPassword())
                .build();
    }

}
