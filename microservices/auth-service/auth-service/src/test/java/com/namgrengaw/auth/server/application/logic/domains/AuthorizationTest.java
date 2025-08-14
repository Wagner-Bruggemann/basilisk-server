package com.namgrengaw.auth.server.application.logic.domains;

import com.namgrengaw.auth.server.application.logic.exceptions.InvalidObjectException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AuthorizationTest {

    @Test
    void shouldCreateAuthorizationObjectSuccessfully() {
        // Given
        final String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiYWRtaW4iOnRydWUsImlhdCI6MTUxNjIzOTAyMn0.KMUFsIDTnFmyG3nMiGM6H9FNFUROf3wh7SmqJp-QV30";
        final String refreshToken = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ8.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiYWRtaW4iOnRydWUsImlhdCI6MTUxNjIzOTAyMn0.KMUFsIDTnFmyG3nMiGM6H9FNFUROf3wh7SmqJp-QV30";
        // When
        Authorization authorization = new Authorization(token, refreshToken);
        // Then
        assertNotNull(authorization);
        assertEquals(token, authorization.getToken());
        assertEquals(refreshToken, authorization.getRefreshToken());
    }

    @Test
    void shouldThrowAExceptionOnTryingToCreateAuthorizationObjectWithNullToken() {
        // Given
        final String exceptionMessage = "Either the token or refresh token was null!";
        final String refreshToken = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ8.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiYWRtaW4iOnRydWUsImlhdCI6MTUxNjIzOTAyMn0.KMUFsIDTnFmyG3nMiGM6H9FNFUROf3wh7SmqJp-QV30";
        // When
        InvalidObjectException exception = assertThrows(
                InvalidObjectException.class,
                () -> new Authorization(null, refreshToken)
        );
        // Then
        assertNotNull(exception);
        assertEquals(exceptionMessage, exception.getMessage());
    }

    @Test
    void shouldThrowAExceptionOnTryingToCreateAuthorizationObjectWithNullRefreshToken() {
        // Given
        final String exceptionMessage = "Either the token or refresh token was null!";
        final String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ8.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiYWRtaW4iOnRydWUsImlhdCI6MTUxNjIzOTAyMn0.KMUFsIDTnFmyG3nMiGM6H9FNFUROf3wh7SmqJp-QV30";
        // When
        InvalidObjectException exception = assertThrows(
                InvalidObjectException.class,
                () -> new Authorization(token, null)
        );
        // Then
        assertNotNull(exception);
        assertEquals(exceptionMessage, exception.getMessage());
    }

}