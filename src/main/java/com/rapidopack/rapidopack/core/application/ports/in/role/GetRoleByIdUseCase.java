package com.rapidopack.rapidopack.core.application.ports.in.role;

import com.rapidopack.rapidopack.core.domain.model.role.Role;

import java.util.UUID;

public interface GetRoleByIdUseCase {
    Role getRoleById(UUID id);
}
