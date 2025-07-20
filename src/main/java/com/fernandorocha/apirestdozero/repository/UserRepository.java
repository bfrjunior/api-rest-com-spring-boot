package com.fernandorocha.apirestdozero.repository;

import java.util.Optional;
import java.util.UUID;

import com.fernandorocha.apirestdozero.domain.User;

public interface UserRepository {
    Optional<User> findByEmail(String email);

    Optional<User> findById(UUID id);

    User createUser(User user);

    void deleteUserByID(UUID id);

    User save(User user);
}
