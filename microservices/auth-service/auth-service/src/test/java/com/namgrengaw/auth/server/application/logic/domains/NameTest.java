package com.namgrengaw.auth.server.application.logic.domains;

import com.namgrengaw.auth.server.application.logic.exceptions.InvalidObjectException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NameTest {

    @Test
    void shouldBuildACommonObjectWithoutErrors() {
        // Given
        final String parameterName = "Mock name";
        // When
        Name name = new Name(parameterName);
        // Then
        assertNotNull(name);
        assertEquals(parameterName, name.getValue());
    }

    @Test
    void shouldThrowExceptionWhenTheValueIsNull() {
        // Then
        InvalidObjectException exceptionThrown = assertThrows(
                InvalidObjectException.class,
                () -> new Name(null));
        assertEquals("The value cannot be null or blank", exceptionThrown.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenTheValueIsBlank() {
        // Then
        InvalidObjectException exceptionThrown = assertThrows(
                InvalidObjectException.class,
                () -> new Name(" "));
        assertEquals("The value cannot be null or blank", exceptionThrown.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenTheValueIsEmpty() {
        // When
        InvalidObjectException exceptionThrown = assertThrows(
                InvalidObjectException.class,
                () -> new Name(""));

        // Then
        assertEquals("The value cannot be null or blank", exceptionThrown.getMessage());
    }

    @Test
    void shouldSetCorrectValueFromNameObject() {
        // Given
        final String firstParameterName = "First Mock name";
        final String secondParameterName = "Second Mock name";
        // When
        Name name = new Name(firstParameterName);
        name.setValue(secondParameterName);
        // Then
        assertNotNull(name);
        assertEquals(secondParameterName, name.getValue());
    }

}