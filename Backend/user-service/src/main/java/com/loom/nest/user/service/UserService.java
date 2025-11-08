package com.loom.nest.user.service;

import java.util.Optional;
import java.util.UUID;

import com.loom.nest.user.dto.User.UserCreateRequestDTO;
import com.loom.nest.user.dto.User.UserUpdateRequestDTO;
import com.loom.nest.user.entity.User;

public interface UserService {

    User save(UserCreateRequestDTO userCreateRequestDTO);
    Optional<User> findById(UUID id);
    Optional<User> findByUsername(String username);
    Optional<User> update(UUID id, UserUpdateRequestDTO userUpdateRequestDTO);
    void delete(UUID id);

}