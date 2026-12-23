package com.trippo.user.application;

import com.trippo.user.domain.exception.InvalidCredentialsException;
import com.trippo.user.domain.model.User;
import com.trippo.user.domain.port.PasswordHasher;
import com.trippo.user.domain.port.UserRepository;

public class AuthUserService {

    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;

    public AuthUserService(UserRepository userRepository, PasswordHasher passwordHasher) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
    }

    public User authenticate(String email, String rawPassword) {
        return userRepository.findByEmail(User.normalizeEmail(email))
                .filter(user -> passwordHasher.matches(rawPassword, user.passwordHash()))
                .orElseThrow(InvalidCredentialsException::new);
    }
}
