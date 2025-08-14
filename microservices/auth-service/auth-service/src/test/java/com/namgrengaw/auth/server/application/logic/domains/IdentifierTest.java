package com.namgrengaw.auth.server.application.logic.domains;

import com.namgrengaw.auth.server.application.logic.exceptions.InvalidObjectException;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class IdentifierTest {

    @Test
    void shouldBuildACommonRandomIdentifierWithoutErrors() {
        // When
        Identifier name = new Identifier();
        // Then
        assertNotNull(name);
        assertNotNull(name.getValue());
    }

    @Test
    void shouldBuildACommonPreSettedUpIdentifierWithoutErrors() {
        // Case
        final String identifierValue = "ec995ed5-1ad0-4ee0-8a0c-b071ece669e2";
        // When
        Identifier name = new Identifier(identifierValue);
        // Then
        assertNotNull(name);
        assertEquals(identifierValue, name.getValue());
    }

    @Test
    void shouldBuildACommonPreSettedUpNullValueIdentifierWithoutErrors() {
        // When
        Identifier name = new Identifier(null);
        // Then
        assertNotNull(name);
        assertNotNull(name.getValue());
    }

    @Test
    void shouldThrowExceptionWhenTheValueIsBlank() {
        // Then
        InvalidObjectException exceptionThrown = assertThrows(
                InvalidObjectException.class,
                () -> new Identifier(" "));
        assertEquals("The value cannot be null or blank", exceptionThrown.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenTheValueIsEmpty() {
        // Then
        InvalidObjectException exceptionThrown = assertThrows(
                InvalidObjectException.class,
                () -> new Identifier(""));
        assertEquals("The value cannot be null or blank", exceptionThrown.getMessage());
    }

    @Test
    void shouldSetCorrectValueFromIdentifierObject() {
        // Given
        final String firstParameter = "ec995ed5-1ad0-4ee0-8a0c-b071ece669e2";
        final String secondParameter = "9835e204-78f2-473d-816f-318dba94c4d2";
        // When
        Identifier identifier = new Identifier(firstParameter);
        identifier.setValue(secondParameter);
        // Then
        assertNotNull(identifier);
        assertEquals(secondParameter, identifier.getValue());
    }

    @Test
    void shouldThrowExceptionOnTryingToSetABlankValueForIdentifierObject() {
        // Given
        final String firstParameter = "ec995ed5-1ad0-4ee0-8a0c-b071ece669e2";
        final String secondParameter = " ";
        // When
        Identifier identifier = new Identifier(firstParameter);
        // Then
        InvalidObjectException exceptionThrown = assertThrows(
                InvalidObjectException.class,
                () -> identifier.setValue(secondParameter));
        assertEquals("The value cannot be null or blank", exceptionThrown.getMessage());
    }

    @Test
    void shouldThrowExceptionOnTryingToSetAEmptyValueForIdentifierObject() {
        // Given
        final String firstParameter = "ec995ed5-1ad0-4ee0-8a0c-b071ece669e2";
        final String secondParameter = "";
        // When
        Identifier identifier = new Identifier(firstParameter);
        // Then
        InvalidObjectException exceptionThrown = assertThrows(
                InvalidObjectException.class,
                () -> identifier.setValue(secondParameter));
        assertEquals("The value cannot be null or blank", exceptionThrown.getMessage());
    }

    @Test
    void shouldReturnUUIDBasedOnTheStringPassedToTheIdentifier() {
        // Given
        final String parameter = "ec995ed5-1ad0-4ee0-8a0c-b071ece669e2";
        final UUID parsedUUID = UUID.fromString(parameter);
        // When
        Identifier identifier = new Identifier(parameter);
        // Then
        assertNotNull(identifier);
        assertEquals(parsedUUID, identifier.getUUID());
    }

}