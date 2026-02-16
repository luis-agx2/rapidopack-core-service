package com.rapidopack.rapidopack.core.application.ports.in.role;

import com.rapidopack.rapidopack.core.domain.model.role.Role;

import java.util.List;

public interface GetAllRolesUseCase {
    List<Role> getAllRoles();
}
