package com.namgrengaw.auth.server.application.configs.mapper;

import com.namgrengaw.auth.server.application.adapters.input.dtos.RoleDto;
import com.namgrengaw.auth.server.application.adapters.output.entities.RoleEntity;
import com.namgrengaw.auth.server.application.configs.mapper.contract.DefaultMapper;
import com.namgrengaw.auth.server.application.logic.domains.*;

public class RolesMapping implements DefaultMapper<Role, RoleDto, RoleEntity> {

    @Override
    public Role domainFromDto(RoleDto dto) {
        if(dto.getName() == null) {
            return new Role(new Identifier(dto.getId()));
        }
        return new Role(
                new Identifier(dto.getId()),
                new Name(dto.getName())
        );
    }

    @Override
    public Role domainFromEntity(RoleEntity entity) {
        return new Role(
                new Identifier(entity.getId().toString()),
                new Name(entity.getName())
        );
    }

    @Override
    public RoleDto dtoFromDomain(Role domain) {
        return RoleDto.builder()
                .id(domain.getId().getValue())
                .name(domain.getName().getValue())
                .build();
    }

    @Override
    public RoleEntity entityFromDomain(Role domain) {
        return RoleEntity.builder()
                .id(domain.getId().getUUID())
                .name(domain.getName().getValue())
                .build();
    }
}
