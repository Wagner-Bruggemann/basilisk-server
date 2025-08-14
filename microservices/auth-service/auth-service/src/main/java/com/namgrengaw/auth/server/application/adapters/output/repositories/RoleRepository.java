package com.namgrengaw.auth.server.application.adapters.output.repositories;

import com.namgrengaw.auth.server.application.adapters.output.entities.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RoleRepository extends JpaRepository<RoleEntity, UUID> {
}
