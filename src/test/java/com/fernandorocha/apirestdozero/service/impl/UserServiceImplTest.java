package com.fernandorocha.apirestdozero.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.fernandorocha.apirestdozero.domain.User;
import com.fernandorocha.apirestdozero.repository.UserRepository;
import com.fernandorocha.apirestdozero.service.dto.CreateUserCommand;
import com.fernandorocha.apirestdozero.service.exceptions.EmailAlreadyExistException;
import com.fernandorocha.apirestdozero.service.exceptions.UserNotFoundException;

@TestInstance(Lifecycle.PER_CLASS)
public class UserServiceImplTest {

        private UserServiceImpl service;
        @Mock
        private UserRepository userRepository;
        @Mock
        private PasswordEncoder encoder;
        private Object userServiceImpl;

        @BeforeAll
        void setup() {
                MockitoAnnotations.openMocks(this);
                service = new UserServiceImpl(userRepository, encoder);
        }

        @BeforeEach
        void setUpEach() {
                reset(this.encoder, this.userRepository);
        }

        @Test
        void itShouldCreateTheUserIfEmailIsAvailable() {
                // given
                var command = new CreateUserCommand("John Doe", "john.doe@gmail.com", "123456");

                when(this.encoder.encode(command.password()))
                                .thenReturn("encodedPassword");

                when(this.userRepository.findByEmail(command.email()))
                                .thenReturn(Optional.empty());

                when(this.userRepository.createUser(any(User.class)))
                                .thenAnswer(invoke -> {
                                        var user = invoke.getArgument(0, User.class);
                                        return user;
                                });

                // when
                var userID = service.createUser(command);

                // then
                assertNotNull(userID);
                verify(this.encoder, times(1))
                                .encode(command.password());

                verify(this.userRepository, times(1))
                                .findByEmail(command.email());

                var captor = ArgumentCaptor.forClass(User.class);

                verify(this.userRepository, times(1))
                                .createUser(captor.capture());

                var createdUser = captor.getValue();
                assertEquals(createdUser.getPassword(), "encodedPassword");
                assertEquals(createdUser.getId(), userID);
        }

        @Test
        void itShouldThrowAnErrorIfEmailIsAlreadyInUse() {
                // given
                var command = new CreateUserCommand("John Doe", "john.doe@gmail.com", "123456");

                when(this.userRepository.findByEmail(command.email()))
                                .thenReturn(Optional.of(User.builder().build()));

                // when & then
                assertThrows(EmailAlreadyExistException.class,
                                () -> service.createUser(command));

                verify(this.encoder, times(0))
                                .encode(any());

                verify(this.userRepository, times(1))
                                .findByEmail(command.email());

                verify(this.userRepository, times(0))
                                .createUser(any());
        }

}
