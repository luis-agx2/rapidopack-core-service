package com.rapidopack.rapidopack.core.application.usecase.role;

import com.rapidopack.rapidopack.core.application.ports.in.role.DeleteRoleUseCase;
import com.rapidopack.rapidopack.core.application.ports.out.RoleRepositoryPort;
import com.rapidopack.rapidopack.core.domain.exception.BusinessException;
import com.rapidopack.rapidopack.core.domain.model.role.Role;

import java.util.Optional;
import java.util.UUID;

public class DeleteRoleUseCaseImpl implements DeleteRoleUseCase {
    private RoleRepositoryPort roleRepositoryPort;

    public DeleteRoleUseCaseImpl(RoleRepositoryPort roleRepositoryPort) {
        this.roleRepositoryPort = roleRepositoryPort;
    }

    @Override
    public void deleteRoleById(UUID id) {
        Optional<Role> role = roleRepositoryPort.findById(id);

        if  (role.isEmpty()) {
            throw new BusinessException("role_not_found", "Role not found");
        }

        roleRepositoryPort.deleteById(id);
    }
}
