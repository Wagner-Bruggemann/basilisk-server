package com.namgrengaw.auth.server.application.logic.domains;

import com.namgrengaw.auth.server.application.logic.exceptions.InvalidObjectException;

import java.util.UUID;

public class Identifier {

    private String value;

    public Identifier() {
        this.value = UUID.randomUUID().toString();
    }

    public Identifier(String value) {
        this();
        if(isNull(value)) return;
        evaluate(value);
        this.value = value;
    }

    private boolean isNull(String value) {
        return value == null;
    }

    private void evaluate(String value) {
        if(isValid(value)) {
            throw new InvalidObjectException("The value cannot be null or blank");
        }
    }

    private boolean isValid(String value) {
        return value.isBlank();
    }

    public String getValue() {
        return value;
    }

    public UUID getUUID() {
        return UUID.fromString(value);
    }

    public void setValue(String value) {
        evaluate(value);
        this.value = value;
    }
}
