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
import com.fernandorocha.apirestdozero.service.exceptions.UserNotFoundException;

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

    public void updateUserByID(UUID userID, String name, String email, Optional<String> publicKey) {
        var user = this.userRepository.findById(userID)
                .orElseThrow(() -> new UserNotFoundException());
        user.setName(name);
        user.setEmail(email);
        this.userRepository.save(user);
    }

    public void updateUser(UUID id, Object password) {
        var user = this.userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException());
        if (password instanceof String) {
            var passwordEncoded = encoder.encode((String) password);
            user.setPassword(passwordEncoded);
        }
        this.userRepository.save(user);
    }

    public UserDTO getUserByID(UUID userID) {
        var user = this.userRepository.findById(userID)
                .orElseThrow(() -> new UserNotFoundException());

        return new UserDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getCreatedAt(),
                user.getUpdatedAt());
    }

}
