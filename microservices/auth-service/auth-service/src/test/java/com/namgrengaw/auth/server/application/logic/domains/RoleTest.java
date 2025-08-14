package com.namgrengaw.auth.server.application.logic.domains;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoleTest {

    @Test
    void shouldCreateAnEmptyRoleObjectSuccessfully() {
        // When
        Role role = new Role();
        // Then
        assertNotNull(role);
        assertNull(role.getId());
        assertEquals("Not declared", role.getName().getValue());
    }

    @Test
    void shouldCreateAnRoleObjectWithAnIdSuccessfully() {
        // Given
        Identifier id = new Identifier();
        // When
        Role role = new Role(id);
        // Then
        assertNotNull(role);
        assertNotNull(role.getId());
        assertEquals(id, role.getId());
        assertEquals("Not declared", role.getName().getValue());
    }

    @Test
    void shouldCreateAnRoleObjectWithAnIdAndNameSuccessfully() {
        // Given
        Identifier id = new Identifier();
        Name name = new Name("Mock role");
        // When
        Role role = new Role(id, name);
        // Then
        assertNotNull(role);
        assertNotNull(role.getId());
        assertEquals(id, role.getId());
        assertEquals(name, role.getName());
        assertEquals(name.getValue(), role.getName().getValue());
    }

    @Test
    void shouldUpdateAnRoleObjectWithAnIdAndNameSuccessfully() {
        // Given
        Identifier id = new Identifier();
        Identifier newId = new Identifier();
        Name name = new Name("Mock role");
        Name newName = new Name("New Mock role");
        // When
        Role role = new Role(id, name);
        role.setId(newId);
        role.setName(newName);
        // Then
        assertNotNull(role);
        assertNotNull(role.getId());
        assertNotEquals(id, role.getId());
        assertNotEquals(name, role.getName());
        assertNotEquals(name.getValue(), role.getName().getValue());
        assertEquals(newId, role.getId());
        assertEquals(newName, role.getName());
        assertEquals(newName.getValue(), role.getName().getValue());
    }


}