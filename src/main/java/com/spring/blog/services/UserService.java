package com.spring.blog.services;

import com.spring.blog.domain.entities.User;

import java.util.List;
import java.util.UUID;

public interface UserService {
    User getUserById(UUID userId);
}
