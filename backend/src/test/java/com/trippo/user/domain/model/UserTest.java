package com.trippo.user.domain.model;

import org.junit.jupiter.api.Test;
import com.trippo.shared.domain.exception.InvalidInputException;
import com.trippo.user.domain.model.User;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class UserTest {

    private static final Instant NOW = Instant.parse("2026-12-22T10:00:00Z");

    @Test
    void normalizesEmailAndTrimsName() {
        User user = User.register("  Darius    ", "Darius@Ejemplo.COM", "$2a$10$hash", NOW);

        assertThat(user.name()).isEqualTo("Darius");
        assertThat(user.email()).isEqualTo("darius@ejemplo.com");
        assertThat(user.id()).isNull();
        assertThat(user.createdAt()).isEqualTo(NOW);
    }

    @Test
    void rejectsInvalidEmail() {
        assertThatThrownBy(() -> User.register("Darius", "darius-ejemplo", "$2a$10$hash", NOW))
                .isInstanceOf(InvalidInputException.class);
    }

    @Test
    void rejectsInvalidName() {
        assertThatThrownBy(() -> User.register("   ", "darius@ejemplo.com", "$2a$10$hash", NOW));
    }

    @Test
    void rejectsMissingPasswordHash() {
        assertThatThrownBy(() -> User.register("Darius", "darius@ejemplo.com", "", NOW));
    }
}
