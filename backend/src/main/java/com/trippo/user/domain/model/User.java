package com.trippo.user.domain.model;

import com.trippo.shared.domain.exception.InvalidInputException;

import java.time.Instant;
import java.util.Locale;
import java.util.regex.Pattern;

public record User(
        Long id,
        String name,
        String email,
        String passwordHash,
        Instant createdAt
) {
    public static final Pattern EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    public User {
        if (name == null || name.isBlank()) {
            throw new InvalidInputException("El nombre es obligatorio");
        }

        if (email == null || !EMAIL.matcher(email.trim()).matches()) {
            throw new InvalidInputException("Email no valido!");
        }

        if (passwordHash == null || passwordHash.isBlank()) {
            throw new InvalidInputException("La contraseña es obligatoria");
        }

        name = name.trim();
        email = normalizeEmail(email);
    }

    public static User register(String name, String email, String passwordHash, Instant now) {
        return new User(null, name, email, passwordHash, now);
    }

    public static String normalizeEmail(String email) {
        return email == null ? null : email.trim().toLowerCase(Locale.ROOT);
    }
}
