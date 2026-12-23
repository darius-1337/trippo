package com.trippo.user.infrastructure.persistence;

import com.trippo.user.domain.exception.EmailExistsException;
import com.trippo.user.domain.model.User;
import com.trippo.user.domain.port.UserRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JpaUserRepositoryAdapter implements UserRepository {

    private final SpringDataUserRepository jpa;

    public JpaUserRepositoryAdapter(SpringDataUserRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return jpa.findByEmail(email).map(UserJpaEntity::toDomain);
    }

    @Override
    public Optional<User> findById(Long id) {
        return jpa.findById(id).map(UserJpaEntity::toDomain);
    }

    @Override
    public boolean existsByEmail(String email) {
        return jpa.existsByEmail(email);
    }

    @Override
    public User save(User user) {
        try {
            return jpa.saveAndFlush(UserJpaEntity.fromDomain(user)).toDomain();
        } catch (DataIntegrityViolationException e) {
            throw new EmailExistsException();
        }
    }
}
