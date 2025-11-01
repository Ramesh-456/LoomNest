package com.loom.nest.user.service;

import com.loom.nest.user.dto.auth.AuthRequestDTO;
import com.loom.nest.user.dto.auth.AuthResponseDTO;
import com.loom.nest.user.dto.auth.RegisterRequestDTO;
import com.loom.nest.user.entity.User;

public interface AuthService {

    User register(RegisterRequestDTO dto);
    AuthResponseDTO login(AuthRequestDTO dto);

}
