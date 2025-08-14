package com.namgrengaw.auth.server.application.logic.domains;

import com.namgrengaw.auth.server.application.logic.exceptions.InvalidObjectException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Objects;

public class Password {

    private String value;

    public Password(String value) {
        evaluate(value);
        this.value = value;
    }

    public boolean checkPassword(Password password) {
        final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        final String encriptedValue = encoder.encode(value);
        return encoder.matches(password.getValue(), encriptedValue);
    }

    private void evaluate(String value) {
        if(isValid(value)) {
            throw new InvalidObjectException("The value cannot be null or blank");
        }
    }

    private boolean isValid(String value) {
        return value == null || value.isBlank();
    }

    public String getValue() {
        return value;
    }

    public void update(String value) {
        evaluate(value);
        this.value = value;
    }


    @Override
    public boolean equals(Object object) {
        if (isNotAPassword(object)) return false;
        Password password = (Password) object;
        return Objects.equals(value, password.value);
    }

    private boolean isNotAPassword(Object object) {
        return object == null || getClass() != object.getClass();
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }
}
