package com.rapidopack.rapidopack.core.application.usecase.role;

import com.rapidopack.rapidopack.core.application.ports.in.role.CreateRoleUseCase;
import com.rapidopack.rapidopack.core.application.ports.out.RoleRepositoryPort;
import com.rapidopack.rapidopack.core.domain.exception.BusinessException;
import com.rapidopack.rapidopack.core.domain.model.role.Role;

import java.util.Optional;


public class CreateRoleUseCaseImpl implements CreateRoleUseCase {
    private final RoleRepositoryPort roleRepositoryPort;

    public CreateRoleUseCaseImpl(RoleRepositoryPort roleRepositoryPort) {
        this.roleRepositoryPort = roleRepositoryPort;
    }

    @Override
    public Role create(Role role) {
        Optional<Role> existingRole = roleRepositoryPort.findByName(role.getName());

        existingRole.ifPresent(r -> {
            throw new BusinessException("role_exists", "Role already exists");
        });

        return roleRepositoryPort.save(role);
    }
}
