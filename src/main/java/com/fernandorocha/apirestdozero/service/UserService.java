package com.fernandorocha.apirestdozero.service;

import java.util.Optional;
import java.util.UUID;

import com.fernandorocha.apirestdozero.service.dto.CreateUserCommand;
import com.fernandorocha.apirestdozero.service.dto.UserDTO;

public interface UserService {

    UUID createUser(CreateUserCommand command);

    UserDTO getUserByID(UUID id);

    void deleteUserByID(UUID id);

    void updateUserByID(UUID userID, String name, String email, Optional<String> publicKey);

    void updateUser(UUID id, Object password);
}
