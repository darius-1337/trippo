package com.trippo.user.application;

import com.trippo.shared.domain.exception.InvalidInputException;
import com.trippo.user.domain.exception.EmailExistsException;
import com.trippo.user.domain.model.User;
import com.trippo.user.domain.port.PasswordHasher;
import com.trippo.user.domain.port.UserRepository;

import java.nio.charset.StandardCharsets;
import java.time.Clock;
import java.time.Instant;

public class RegisterUserService {

    private static final int MIN_PASSWORD_LENGTH = 8;
    private static final int MAX_PASSWORD_BYTES = 72;

    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;
    private final Clock clock;

    public RegisterUserService(UserRepository userRepository, PasswordHasher passwordHasher, Clock clock) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
        this.clock = clock;
    }

    public User register(String name, String email, String rawPassword) {
        validatePassword(rawPassword);

        String normalizedEmail = User.normalizeEmail(email);

        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new EmailExistsException();
        }

        String hash = passwordHasher.hash(rawPassword);

            return userRepository.save(User.register(name, normalizedEmail, hash, Instant.now(clock)));
    }

    private void validatePassword(String rawPassword) {
        if (rawPassword == null || rawPassword.length() < MIN_PASSWORD_LENGTH) {
            throw new InvalidInputException("La contraseña tiene que tener al menos 8 caracteres");
        }
        if (rawPassword.getBytes(StandardCharsets.UTF_8).length > MAX_PASSWORD_BYTES) {
            throw new InvalidInputException("La contraseña es demasiado larga");
        }
    }
}
