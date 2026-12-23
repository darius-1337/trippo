package com.trippo.user.application;

import com.trippo.shared.domain.exception.InvalidInputException;
import com.trippo.user.domain.exception.EmailExistsException;
import com.trippo.user.domain.model.User;
import com.trippo.user.domain.port.PasswordHasher;
import com.trippo.user.domain.port.UserRepository;
import org.junit.jupiter.api.Test;

import java.time.Clock;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class RegisterUserTest {

    private final UserRepository user = mock(UserRepository.class);
    private final PasswordHasher hasher = mock(PasswordHasher.class);
    private final RegisterUserService service = new RegisterUserService(user, hasher, Clock.systemUTC());

    @Test
    void savesHashNotRawPasswd() {
        when(hasher.hash("12345678")).thenReturn("hash-falso");
        when(user.save(any(User.class))).thenAnswer(call -> call.getArgument(0));

        User user = service.register("Darius", "Darius@Ejemplo.com", "12345678");

        assertThat(user.passwordHash()).isEqualTo("hash-falso");
        assertThat(user.email()).isEqualTo("darius@ejemplo.com");
    }

    @Test
    void rejectDuplicatedEmail() {
        when(user.existsByEmail("darius@ejemplo.com")).thenReturn(true);

        assertThatThrownBy(() -> service.register("Darius", "darius@ejemplo.com", "12345678"))
                .isInstanceOf(EmailExistsException.class);
        verify(user, never()).save(any());
    }

    @Test
    void rejectShortPasswd() {
        assertThatThrownBy(() -> service.register("Darius", "darius@ejemplo.com", "1234"))
                .isInstanceOf(InvalidInputException.class);
    }
}
