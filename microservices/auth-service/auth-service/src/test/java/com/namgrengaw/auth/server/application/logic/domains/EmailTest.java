package com.namgrengaw.auth.server.application.logic.domains;

import com.namgrengaw.auth.server.application.logic.exceptions.InvalidObjectException;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class EmailTest {

    @Test
    void shouldBuildAValidEmailWithoutErrors() {
        // Given
        final String emailValue = "test@mail.com";
        // When
        Email email = new Email(emailValue);
        // Then
        assertNotNull(email);
        assertEquals(emailValue, email.getValue());
    }

    @Test
    void shouldBuildAValidEmailWithoutErrorsIfPrefixHasDot() {
        // Given
        final String emailValue = "test.123@mail.com";
        // When
        Email email = new Email(emailValue);
        // Then
        assertNotNull(email);
        assertEquals(emailValue, email.getValue());
    }

    @Test
    void shouldThrowExceptionWhenTheValueIsBlank() {
        // Then
        InvalidObjectException exceptionThrown = assertThrows(
                InvalidObjectException.class,
                () -> new Email(" "));
        assertEquals("The value cannot be null or blank", exceptionThrown.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenTheValueIsEmpty() {
        // Then
        InvalidObjectException exceptionThrown = assertThrows(
                InvalidObjectException.class,
                () -> new Email(""));
        assertEquals("The value cannot be null or blank", exceptionThrown.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenTheValueIsNull() {
        // Then
        InvalidObjectException exceptionThrown = assertThrows(
                InvalidObjectException.class,
                () -> new Email(null));
        assertEquals("The value cannot be null or blank", exceptionThrown.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenTheValueIsNotAValidEmail() {
        // Then
        InvalidObjectException exceptionThrown = assertThrows(
                InvalidObjectException.class,
                () -> new Email("test"));
        assertEquals("The value it's not a valid email", exceptionThrown.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenTheValueIsMissingAtSign() {
        // Then
        InvalidObjectException exceptionThrown = assertThrows(
                InvalidObjectException.class,
                () -> new Email("testmail.com"));
        assertEquals("The value it's not a valid email", exceptionThrown.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenTheValueHasMoreThanOneAtSign() {
        // Then
        InvalidObjectException exceptionThrown = assertThrows(
                InvalidObjectException.class,
                () -> new Email("test@@mail.com"));
        assertEquals("The value it's not a valid email", exceptionThrown.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenTheValueIsMissingDotSign() {
        // Then
        InvalidObjectException exceptionThrown = assertThrows(
                InvalidObjectException.class,
                () -> new Email("test@mailcom"));
        assertEquals("The value it's not a valid email", exceptionThrown.getMessage());
    }

    @Test
    void shouldSetCorrectValueFromIdentifierObject() {
        // Given
        final String firstParameter = "test@mail.com";
        final String secondParameter = "mock1234@newmail.org";
        // When
        Email email = new Email(firstParameter);
        email.setValue(secondParameter);
        // Then
        assertNotNull(email);
        assertEquals(secondParameter, email.getValue());
    }

    @Test
    void shouldSetCorrectValueIfPrefixHasDotFromIdentifierObject() {
        // Given
        final String firstParameter = "test@mail.com";
        final String secondParameter = "mock.1234@newmail.org";
        // When
        Email email = new Email(firstParameter);
        email.setValue(secondParameter);
        // Then
        assertNotNull(email);
        assertEquals(secondParameter, email.getValue());
    }

    @Test
    void shouldThrowExceptionOnTryingToSetABlankValueForEmailObject() {
        // Given
        final String firstParameter = "test@mail.com";
        final String secondParameter = " ";
        // When
        Email email = new Email(firstParameter);
        // Then
        InvalidObjectException exceptionThrown = assertThrows(
                InvalidObjectException.class,
                () -> email.setValue(secondParameter));
        assertEquals("The value cannot be null or blank", exceptionThrown.getMessage());
    }

    @Test
    void shouldThrowExceptionOnTryingToSetEmptyValueForEmailObject() {
        // Given
        final String firstParameter = "test@mail.com";
        final String secondParameter = "";
        // When
        Email email = new Email(firstParameter);
        // Then
        InvalidObjectException exceptionThrown = assertThrows(
                InvalidObjectException.class,
                () -> email.setValue(secondParameter));
        assertEquals("The value cannot be null or blank", exceptionThrown.getMessage());
    }

    @Test
    void shouldThrowExceptionOnTryingToSetNullValueForEmailObject() {
        // Given
        final String firstParameter = "test@mail.com";
        // When
        Email email = new Email(firstParameter);
        // Then
        InvalidObjectException exceptionThrown = assertThrows(
                InvalidObjectException.class,
                () -> email.setValue(null));
        assertEquals("The value cannot be null or blank", exceptionThrown.getMessage());
    }

    @Test
    void shouldThrowExceptionOnTryingToSetInvalidEmailValueForEmailObject() {
        // Given
        final String firstParameter = "test@mail.com";
        final String secondParameter = "mock1234newmailorg";
        // When
        Email email = new Email(firstParameter);
        // Then
        InvalidObjectException exceptionThrown = assertThrows(
                InvalidObjectException.class,
                () -> email.setValue(secondParameter));
        assertEquals("The value it's not a valid email", exceptionThrown.getMessage());
    }

    @Test
    void shouldThrowExceptionOnTryingToSetEmailValueWithoutAtSignForEmailObject() {
        // Given
        final String firstParameter = "test@mail.com";
        final String secondParameter = "mock1234newmail.org";
        // When
        Email email = new Email(firstParameter);
        // Then
        InvalidObjectException exceptionThrown = assertThrows(
                InvalidObjectException.class,
                () -> email.setValue(secondParameter));
        assertEquals("The value it's not a valid email", exceptionThrown.getMessage());
    }

    @Test
    void shouldThrowExceptionOnTryingToSetEmailValueWithTwoOrMoreAtSignForEmailObject() {
        // Given
        final String firstParameter = "test@mail.com";
        final String secondParameter = "mock1234@@newmail.org";
        // When
        Email email = new Email(firstParameter);
        // Then
        InvalidObjectException exceptionThrown = assertThrows(
                InvalidObjectException.class,
                () -> email.setValue(secondParameter));
        assertEquals("The value it's not a valid email", exceptionThrown.getMessage());
    }

    @Test
    void shouldThrowExceptionOnTryingToSetEmailValueWithoutDotSignForEmailObject() {
        // Given
        final String firstParameter = "test@mail.com";
        final String secondParameter = "mock1234@newmailorg";
        // When
        Email email = new Email(firstParameter);
        // Then
        InvalidObjectException exceptionThrown = assertThrows(
                InvalidObjectException.class,
                () -> email.setValue(secondParameter));
        assertEquals("The value it's not a valid email", exceptionThrown.getMessage());
    }

    @Test
    void shouldReturnCorrectEmail() {
        // Given
        final String firstParameter = "test@mail.com";
        // When
        Email email = new Email(firstParameter);
        // Then
        assertNotNull(email);
        assertEquals(firstParameter, email.getValue());
    }

}