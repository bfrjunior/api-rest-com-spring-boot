package com.fernandorocha.apirestdozero.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.UUID;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.fernandorocha.apirestdozero.controller.dto.CreateUserRequestDTO;
import com.fernandorocha.apirestdozero.service.UserService;
import com.fernandorocha.apirestdozero.service.dto.CreateUserCommand;

@TestInstance(Lifecycle.PER_CLASS)
public class UserControllerTest {

    private UserController userController;

    @Mock
    private UserService userService;

    @BeforeAll
    void setUp() {
        MockitoAnnotations.openMocks(this);
        this.userController = new UserController(this.userService);
    }

    @BeforeEach
    void setUpEach() {
        reset(this.userService);
    }

    void itShouldCallServiceAndReturnCreatedUserID() {
        // given
        var request = new CreateUserRequestDTO(
                "John Doe",
                "john.doe@gmail.com",
                "123456");

        when(this.userService.createUser(any()))
                .thenReturn(UUID.randomUUID());

        // when
        var response = this.userController.createUser(request);
        var body = response.getBody();

        // then
        assertNotNull(body.id());

        var captor = ArgumentCaptor.forClass(CreateUserCommand.class);

        verify(this.userService, times(1))
                .createUser(captor.capture());

        var command = captor.getValue();
        assertEquals(command.email(), request.email());
        assertEquals(command.name(), request.name());
        assertEquals(command.password(), request.password());
    }
}
