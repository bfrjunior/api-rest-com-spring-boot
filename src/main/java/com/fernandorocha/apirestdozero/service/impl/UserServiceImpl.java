package com.fernandorocha.apirestdozero.service.impl;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.fernandorocha.apirestdozero.service.UserService;
import com.fernandorocha.apirestdozero.service.dto.CreateUserCommand;

@Service
public class UserServiceImpl implements UserService {

    public UUID createUser(CreateUserCommand command) {
        return UUID.randomUUID();
    }
}
