package com.namgrengaw.auth.server.application.logic.domains;

public class Role {

    private Identifier id;
    private Name name;

    public Role() {
    }

    public Role(Identifier id) {
        this.id = id;
    }

    public Role(Identifier id, Name name) {
        this.id = id;
        this.name = name;
    }

    public Identifier getId() {
        return id;
    }

    public void setId(Identifier id) {
        this.id = id;
    }

    public Name getName() {
        return name != null ? name : new Name("Not declared");
    }

    public void setName(Name name) {
        this.name = name;
    }
}
