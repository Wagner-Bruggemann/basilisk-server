package com.namgrengaw.auth.server.application.logic.domains;

import com.namgrengaw.auth.server.application.logic.exceptions.InvalidObjectException;

import java.util.regex.Pattern;

public class Email {

    public static final Pattern VALID_EMAIL_ADDRESS_REGEX =
            Pattern.compile("^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,6}$", Pattern.CASE_INSENSITIVE);

    private String value;

    public Email(String value) {
        evaluate(value);
        this.value = value;
    }

    private void evaluate(String value) {
        if(isInvalidValidString(value)) throw new InvalidObjectException("The value cannot be null or blank");
        if(!isValidEmail(value)) throw new InvalidObjectException("The value it's not a valid email");
    }

    private boolean isValidEmail(String value) {
        return VALID_EMAIL_ADDRESS_REGEX.matcher(value).matches();
    }

    private boolean isInvalidValidString(String value) {
        return value == null || value.isBlank();
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        evaluate(value);
        this.value = value;
    }
}
