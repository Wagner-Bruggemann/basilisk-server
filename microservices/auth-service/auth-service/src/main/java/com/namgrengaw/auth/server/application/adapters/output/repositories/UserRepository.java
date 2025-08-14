package com.namgrengaw.auth.server.application.adapters.output.repositories;

import com.namgrengaw.auth.server.application.adapters.output.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<UserEntity, UUID> {

    @Query("""
    SELECT u FROM UserEntity u
    JOIN FETCH u.roles r
    JOIN FETCH r.permissions
    WHERE u.email = :email
    """)
    Optional<UserEntity> findByEmail(String email);

}
