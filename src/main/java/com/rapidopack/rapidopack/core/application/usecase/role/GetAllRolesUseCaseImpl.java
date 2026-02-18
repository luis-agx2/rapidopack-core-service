package com.rapidopack.rapidopack.core.application.usecase.role;

import com.rapidopack.rapidopack.core.application.ports.in.role.GetAllRolesUseCase;
import com.rapidopack.rapidopack.core.application.ports.out.RoleRepositoryPort;
import com.rapidopack.rapidopack.core.domain.model.role.Role;

import java.util.List;

public class GetAllRolesUseCaseImpl implements GetAllRolesUseCase {
    private final RoleRepositoryPort roleRepositoryPort;

    public GetAllRolesUseCaseImpl(RoleRepositoryPort roleRepositoryPort) {
        this.roleRepositoryPort = roleRepositoryPort;
    }

    @Override
    public List<Role> getAllRoles() {
        return roleRepositoryPort.findAll();
    }
}
