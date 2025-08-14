package com.namgrengaw.auth.server.application.logic.domains;

import com.namgrengaw.auth.server.application.logic.exceptions.InvalidObjectException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TokenJwtTest {

    @Test
    void shouldCreateAJwtTokenSuccefully() {
        // Given
        final String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiYWRtaW4iOnRydWUsImlhdCI6MTUxNjIzOTAyMn0.KMUFsIDTnFmyG3nMiGM6H9FNFUROf3wh7SmqJp-QV30";
        // When
        TokenJwt jwtToken = new TokenJwt(token);
        // Then
        assertNotNull(jwtToken);
        assertEquals(token, jwtToken.getValue());
    }

    @Test
    void shouldThrowAExceptionOnTryingToCreateAJwtTokenWithEmptyValue() {
        // Given
        final String expectedMessage = "The token cannot be null, empty or blank!";
        // When
        InvalidObjectException exception = assertThrows(
                InvalidObjectException.class,
                () -> new TokenJwt("")
        );
        // Then
        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void shouldThrowAExceptionOnTryingToCreateAJwtTokenWithBlankValue() {
        // Given
        final String expectedMessage = "The token cannot be null, empty or blank!";
        // When
        InvalidObjectException exception = assertThrows(
                InvalidObjectException.class,
                () -> new TokenJwt(" ")
        );
        // Then
        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void shouldThrowAExceptionOnTryingToCreateAJwtTokenWithNullValue() {
        // Given
        final String expectedMessage = "The token cannot be null, empty or blank!";
        // When
        InvalidObjectException exception = assertThrows(
                InvalidObjectException.class,
                () -> new TokenJwt(null)
        );
        // Then
        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void shouldThrowAExceptionOnTryingToCreateAJwtTokenWithInvalidValue() {
        // Given
        final String token = "invalid.token";
        final String expectedMessage = "This is not a valid JWT Token!";
        // When
        InvalidObjectException exception = assertThrows(
                InvalidObjectException.class,
                () -> new TokenJwt(token)
        );
        // Then
        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void shouldUpdateAJwtTokenSuccefully() {
        // Given
        final String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiYWRtaW4iOnRydWUsImlhdCI6MTUxNjIzOTAyMn0.KMUFsIDTnFmyG3nMiGM6H9FNFUROf3wh7SmqJp-QV30";
        final String newToken = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ8.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiYWRtaW4iOnRydWUsImlhdCI6MTUxNjIzOTAyMn0.KMUFsIDTnFmyG3nMiGM6H9FNFUROf3wh7SmqJp-TV30";

        // When
        TokenJwt jwtToken = new TokenJwt(token);
        jwtToken.update(newToken);

        // Then
        assertNotNull(jwtToken);
        assertEquals(newToken, jwtToken.getValue());
    }

    @Test
    void shouldThrowAExceptionOnTryingToUpdateAJwtTokenWithEmptyValue() {
        // Given
        final String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiYWRtaW4iOnRydWUsImlhdCI6MTUxNjIzOTAyMn0.KMUFsIDTnFmyG3nMiGM6H9FNFUROf3wh7SmqJp-QV30";
        final String expectedMessage = "The token cannot be null, empty or blank!";
        // When
        TokenJwt jwtToken = new TokenJwt(token);
        InvalidObjectException exception = assertThrows(
                InvalidObjectException.class,
                () -> jwtToken.update("")
        );
        // Then
        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void shouldThrowAExceptionOnTryingToUpdateAJwtTokenWithBlankValue() {
        // Given
        final String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiYWRtaW4iOnRydWUsImlhdCI6MTUxNjIzOTAyMn0.KMUFsIDTnFmyG3nMiGM6H9FNFUROf3wh7SmqJp-QV30";
        final String expectedMessage = "The token cannot be null, empty or blank!";
        // When
        TokenJwt jwtToken = new TokenJwt(token);
        InvalidObjectException exception = assertThrows(
                InvalidObjectException.class,
                () -> jwtToken.update(" ")
        );
        // Then
        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void shouldThrowAExceptionOnTryingToUpdateAJwtTokenWithNullValue() {
        // Given
        final String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiYWRtaW4iOnRydWUsImlhdCI6MTUxNjIzOTAyMn0.KMUFsIDTnFmyG3nMiGM6H9FNFUROf3wh7SmqJp-QV30";
        final String expectedMessage = "The token cannot be null, empty or blank!";
        // When
        TokenJwt jwtToken = new TokenJwt(token);
        InvalidObjectException exception = assertThrows(
                InvalidObjectException.class,
                () -> jwtToken.update(null)
        );
        // Then
        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void shouldThrowAExceptionOnTryingToUpdateAJwtTokenWithInvalidValue() {
        // Given
        final String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiYWRtaW4iOnRydWUsImlhdCI6MTUxNjIzOTAyMn0.KMUFsIDTnFmyG3nMiGM6H9FNFUROf3wh7SmqJp-QV30";
        final String newToken = "invalid.token";
        final String expectedMessage = "This is not a valid JWT Token!";
        // When
        TokenJwt jwtToken = new TokenJwt(token);
        InvalidObjectException exception = assertThrows(
                InvalidObjectException.class,
                () -> jwtToken.update(newToken)
        );
        // Then
        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
    }

}