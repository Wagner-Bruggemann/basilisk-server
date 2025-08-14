package com.namgrengaw.auth.server.application.logic.domains;

import java.util.List;
import java.util.UUID;

public class User {

    private Identifier id;
    private Name name;
    private Email email;
    private Password password;
    private List<Role> roles;

    public User() {
    }

    public User(Email email, Password password) {
        this.email = email;
        this.password = password;
    }

    public User(Identifier id, Name name, Email email, Password password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public User(Identifier id, Name name, Email email, Password password, List<Role> roles) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.roles = roles;
    }

    public String getId() {
        return id.getValue();
    }

    public UUID getRawId() {
        return id.getUUID();
    }

    public void setId(Identifier id) {
        this.id = id;
    }

    public String getName() {
        return name.getValue();
    }

    public void setName(Name name) {
        this.name = name;
    }

    public String getEmail() {
        return email.getValue();
    }

    public void setEmail(Email email) {
        this.email = email;
    }

    public String getPassword() {
        if(password == null)
            return "N/A";
        return password.getValue();
    }

    public void setPassword(Password password) {
        this.password = password;
    }

    public List<Role> getRoles() {
        return roles;
    }

    public void setRoles(List<Role> roles) {
        this.roles = roles;
    }
}
