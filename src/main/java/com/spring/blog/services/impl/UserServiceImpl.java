package com.spring.blog.services.impl;

import com.spring.blog.domain.entities.User;
import com.spring.blog.repositories.UserRepository;
import com.spring.blog.services.UserService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User getUserById(UUID userId) {
        return userRepository.findById(userId)
                .orElseThrow(EntityNotFoundException::new);

    }
}
