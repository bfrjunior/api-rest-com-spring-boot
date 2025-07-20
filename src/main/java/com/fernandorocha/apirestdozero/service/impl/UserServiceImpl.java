package com.fernandorocha.apirestdozero.service.impl;

import java.util.UUID;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.fernandorocha.apirestdozero.domain.User;
import com.fernandorocha.apirestdozero.repository.UserRepository;
import com.fernandorocha.apirestdozero.service.UserService;
import com.fernandorocha.apirestdozero.service.dto.CreateUserCommand;
import com.fernandorocha.apirestdozero.service.dto.UserDTO;
import com.fernandorocha.apirestdozero.service.exceptions.EmailAlreadyExistException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder encoder;

    public UUID createUser(CreateUserCommand command) {
        var userOptional = this.userRepository.findByEmail(command.email());

        if (userOptional.isPresent()) {
            throw new EmailAlreadyExistException();
        }

        var passwordEncoded = encoder.encode(command.password());

        var user = User.builder()
                .name(command.name())
                .email(command.email())
                .password(passwordEncoded)
                .build();

        User createdUser = this.userRepository.createUser(user);
        return createdUser.getId();
    }

    public void deleteUserByID(UUID id) {
        this.userRepository.deleteUserByID(id);
    }

    public void updateUser(UUID id, String password) {

    }

}
