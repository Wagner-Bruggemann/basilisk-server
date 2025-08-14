package com.namgrengaw.auth.server.application.logic.domains;

import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    private Identifier id = new Identifier("ec995ed5-1ad0-4ee0-8a0c-b071ece669e2");
    private Name name = new Name("Name");
    private Email email = new Email("test@mail.com");
    private Password password = new Password("Secret");
    private List<Role> roles = new ArrayList<>();

    @Test
    void shouldCreateAEmptyUserObjectSuccessfully() {
        // When
        User user = new User();
        // Then
        assertNotNull(user);
        assertThrows(NullPointerException.class, user::getId);
        assertThrows(NullPointerException.class, user::getRawId);
        assertThrows(NullPointerException.class, user::getName);
        assertThrows(NullPointerException.class, user::getEmail);
        assertEquals("N/A", user.getPassword());
        assertNull(user.getRoles());
    }

    @Test
    void shouldCreateAUserObjectWithEmailAndPasswordSuccessfully() {
        // When
        User user = new User(email, password);
        // Then
        assertNotNull(user);
        assertNotNull(user.getPassword());
        assertNotNull(user.getEmail());
        assertThrows(NullPointerException.class, user::getId);
        assertThrows(NullPointerException.class, user::getRawId);
        assertThrows(NullPointerException.class, user::getName);
        assertNull(user.getRoles());
    }

    @Test
    void shouldCreateAUserObjectWithIdentifierAndNameAndEmailAndPasswordSuccessfully() {
        // When
        User user = new User(id, name,email, password);
        // Then
        assertNotNull(user);
        assertNotNull(user.getPassword());
        assertNotNull(user.getName());
        assertNotNull(user.getId());
        assertNotNull(user.getRawId());
        assertNotNull(user.getEmail());
        assertNull(user.getRoles());
    }

    @Test
    void shouldCreateAUserObjectWithIdentifierAndNameAndEmailAndPasswordAndRolesSuccessfully() {
        // When
        User user = new User(id, name,email, password, roles);

        // Then
        assertNotNull(user);
        assertNotNull(user.getPassword());
        assertNotNull(user.getName());
        assertNotNull(user.getId());
        assertNotNull(user.getEmail());
        assertNotNull(user.getRoles());
    }

    @Test
    void shouldUpdateAUserObjectWithIdentifierAndNameAndEmailAndPasswordAndRolesSuccessfully() {
        // When
        User user = new User(id, name, email, password, roles);

        user.setId(id);
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        user.setRoles(roles);
        // Then
        assertNotNull(user);
        assertNotNull(user.getPassword());
        assertNotNull(user.getName());
        assertNotNull(user.getId());
        assertNotNull(user.getEmail());
        assertNotNull(user.getRoles());
    }

}