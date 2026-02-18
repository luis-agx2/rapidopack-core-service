package com.rapidopack.rapidopack.core.application.usecase.role;

import com.rapidopack.rapidopack.core.application.ports.in.role.UpdateRoleUseCase;
import com.rapidopack.rapidopack.core.application.ports.out.RoleRepositoryPort;
import com.rapidopack.rapidopack.core.domain.model.role.Role;

public class UpdateRoleUseCaseImpl implements UpdateRoleUseCase {
    private RoleRepositoryPort roleRepositoryPort;

    public UpdateRoleUseCaseImpl(RoleRepositoryPort roleRepositoryPort) {
        this.roleRepositoryPort = roleRepositoryPort;
    }

    @Override
    public Role updateRole(Role role) {
        return roleRepositoryPort.save(role);
    }
}
