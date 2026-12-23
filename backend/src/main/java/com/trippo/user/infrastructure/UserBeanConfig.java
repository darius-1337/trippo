package com.trippo.user.infrastructure;

import com.trippo.user.application.AuthUserService;
import com.trippo.user.application.RegisterUserService;
import com.trippo.user.domain.port.PasswordHasher;
import com.trippo.user.domain.port.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

@Configuration
public class UserBeanConfig {

    @Bean
    public Clock clock() {
        return Clock.systemUTC();
    }

    @Bean
    public RegisterUserService registerUserService(UserRepository users, PasswordHasher hasher, Clock clock) {
        return new RegisterUserService(users, hasher, clock);
    }

    @Bean
    public AuthUserService authUserService(UserRepository users, PasswordHasher hasher) {
        return new AuthUserService(users, hasher);
    }
}
