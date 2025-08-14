package com.namgrengaw.auth.server;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordHashGenerator {

    public static void main(String... args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String rawPassword;
        if (args.length > 0) {
            rawPassword = args[0];
        } else {
            rawPassword = "Secret";
        }

        String hashedPassword = encoder.encode(rawPassword);
        System.out.println("Senha: " + rawPassword);
        System.out.println("Hash BCrypt: " + hashedPassword);
    }

}
