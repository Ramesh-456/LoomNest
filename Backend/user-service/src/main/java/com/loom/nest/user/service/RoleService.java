package com.loom.nest.user.service;

import java.util.Optional;
import java.util.UUID;

import com.loom.nest.user.dto.role.RoleCreateRequestDTO;
import com.loom.nest.user.dto.role.RoleUpdateRequestDTO;
import com.loom.nest.user.entity.Role;

public interface RoleService {

    Role save(RoleCreateRequestDTO roleCreateRequestDTO);
    Optional<Role> findById(UUID id);
    Optional<Role> update(UUID id, RoleUpdateRequestDTO roleUpdateRequestDTO);
    void delete(UUID id);

}