package com.namgrengaw.auth.server.application.logic.domains;

import com.namgrengaw.auth.server.application.logic.exceptions.InvalidObjectException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordTest {

    @Test
    void shouldCreateACommonPasswordObject() {
        // Given
        final String passwordValue = "Secret";
        // When
        Password password = new Password(passwordValue);
        // Then
        assertNotNull(password);
        assertEquals(passwordValue, password.getValue());
    }

    @Test
    void shouldThrowExceptionWhenTheParameterIsNull() {
        // Given
        final String expectedMessage = "The value cannot be null or blank";

        // When
        InvalidObjectException exception = assertThrows(
                InvalidObjectException.class,
                () -> new Password(null)
        );
        // Then
        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenTheParameterIsEmpty() {
        // Given
        final String expectedMessage = "The value cannot be null or blank";

        // When
        InvalidObjectException exception = assertThrows(
                InvalidObjectException.class,
                () -> new Password("")
        );
        // Then
        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenTheParameterIsBlank() {
        // Given
        final String expectedMessage = "The value cannot be null or blank";

        // When
        InvalidObjectException exception = assertThrows(
                InvalidObjectException.class,
                () -> new Password(" ")
        );
        // Then
        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void shouldCompareSuccessfullyACommonPasswordWithAPreviousPasswordValue() {
        // Given
        final String passwordValue = "Secret";
        // When
        Password objectOne = new Password(passwordValue);
        Password objectTwo = new Password(passwordValue);
        // Then
        assertNotNull(objectOne);
        assertNotNull(objectTwo);
        assertEquals(passwordValue, objectOne.getValue());
        assertEquals(passwordValue, objectTwo.getValue());
        assertTrue(objectOne.checkPassword(objectTwo));
    }

    @Test
    void shouldUpdateTheValueOfACommonPasswordObject() {
        // Given
        final String oldPasswordValue = "Secret";
        final String newPasswordValue = "NewestSecret";
        // When
        Password password = new Password(oldPasswordValue);
        password.update(newPasswordValue);
        // Then
        assertNotNull(password);
        assertEquals(newPasswordValue, password.getValue());
    }

    @Test
    void shouldThrowAExceptionOnTryingToUpdateTheValueOfACommonPasswordObjectWithEmptyString() {
        // Given
        final String oldPasswordValue = "Secret";
        final String expectedMessage = "The value cannot be null or blank";

        // When
        Password password = new Password(oldPasswordValue);
        InvalidObjectException exception = assertThrows(
                InvalidObjectException.class,
                () -> password.update("")
        );

        // Then
        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void shouldThrowAExceptionOnTryingToUpdateTheValueOfACommonPasswordObjectWithBlankString() {
        // Given
        final String oldPasswordValue = "Secret";
        final String expectedMessage = "The value cannot be null or blank";

        // When
        Password password = new Password(oldPasswordValue);
        InvalidObjectException exception = assertThrows(
                InvalidObjectException.class,
                () -> password.update(" ")
        );

        // Then
        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void shouldThrowAExceptionOnTryingToUpdateTheValueOfACommonPasswordObjectWithNullString() {
        // Given
        final String oldPasswordValue = "Secret";
        final String expectedMessage = "The value cannot be null or blank";

        // When
        Password password = new Password(oldPasswordValue);
        InvalidObjectException exception = assertThrows(
                InvalidObjectException.class,
                () -> password.update(null)
        );

        // Then
        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void shouldCompareTwoEqualPasswordsSuccessfully() {
        // Given
        final String passwordValue = "Secret";

        // When
        Password firstPassword = new Password(passwordValue);
        Password secondPassword = new Password(passwordValue);

        // Then
        assertNotNull(firstPassword);
        assertNotNull(secondPassword);
        assertTrue(firstPassword.equals(secondPassword));
    }

    @Test
    void shouldTellThatTwoDifferentPasswordsAreNotEqual() {
        // Given
        final String firstPasswordValue = "Secret";
        final String secondPasswordValue = "terceS";

        // When
        Password firstPassword = new Password(firstPasswordValue);
        Password secondPassword = new Password(secondPasswordValue);

        // Then
        assertNotNull(firstPassword);
        assertNotNull(secondPassword);
        assertFalse(firstPassword.equals(secondPassword));
    }

    @Test
    void shouldCompareTheHashesOfTwoEqualPasswordsSuccessfully() {
        // Given
        final String firstPasswordValue = "Secret";
        final String secondPasswordValue = "Secret";

        Password firstPassword = new Password(firstPasswordValue);
        Password secondPassword = new Password(secondPasswordValue);

        assertNotNull(firstPassword);
        assertNotNull(secondPassword);
        assertEquals(firstPassword, secondPassword);
        assertEquals(firstPassword.hashCode(), secondPassword.hashCode());
    }

    @Test
    void shouldTellThatTwoDifferentPasswordsDoesNotHaveEqualHashes() {
        // Given
        final String firstPasswordValue = "Secret";
        final String secondPasswordValue = "terceS";

        Password firstPassword = new Password(firstPasswordValue);
        Password secondPassword = new Password(secondPasswordValue);

        assertNotNull(firstPassword);
        assertNotNull(secondPassword);
        assertNotEquals(firstPassword, secondPassword);
        assertNotEquals(firstPassword.hashCode(), secondPassword.hashCode());
    }

    @Test
    void shouldTellThatTheSamePasswordsCalledMultipleTimeDoesHaveEqualHashes() {
        // Given
        final String passwordValue = "Secret";

        Password password = new Password(passwordValue);

        assertNotNull(passwordValue);
        assertEquals(password.hashCode(), password.hashCode());
    }

    @Test
    void shouldTellThatTheComparisonBetweenPasswordsAndOtherObjectsAreNotEqual() {
        // Given
        final String passwordValue = "Secret";

        Password password = new Password(passwordValue);

        assertNotNull(passwordValue);
        assertFalse(password.equals(passwordValue));
    }

    @Test
    void shouldTellThatTheComparisonBetweenPasswordsAndOtherNullObjectsAreNotEqual() {
        // Given
        final String passwordValue = "Secret";

        Password password = new Password(passwordValue);

        assertNotNull(passwordValue);
        assertFalse(password.equals(null));
    }

}