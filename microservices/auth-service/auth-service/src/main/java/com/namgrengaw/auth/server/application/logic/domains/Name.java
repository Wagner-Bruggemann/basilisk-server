package com.namgrengaw.auth.server.application.logic.domains;

import com.namgrengaw.auth.server.application.logic.exceptions.InvalidObjectException;

public class Name {

    private String value;

    public Name(String value) {
        guardFunction(value);
        this.value = value;
    }

    private void guardFunction(String value) {
        if(isInvalid(value)) {
            throw new InvalidObjectException("The value cannot be null or blank");
        }
    }

    private boolean isInvalid(String value) {
        return value == null || value.isBlank();
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        guardFunction(value);
        this.value = value;
    }
}
