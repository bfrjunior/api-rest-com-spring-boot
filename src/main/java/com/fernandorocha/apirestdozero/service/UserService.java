package com.fernandorocha.apirestdozero.service;

import java.util.UUID;

import com.fernandorocha.apirestdozero.service.dto.CreateUserCommand;
import com.fernandorocha.apirestdozero.service.dto.UserDTO;

public interface UserService {

    UUID createUser(CreateUserCommand command);

    UserDTO getUserByID(UUID id);

    void deleteUserByID(UUID id);

    void updateUser(UUID id, String password);
}
