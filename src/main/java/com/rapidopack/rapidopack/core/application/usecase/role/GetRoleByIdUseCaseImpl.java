package com.rapidopack.rapidopack.core.application.usecase.role;

import com.rapidopack.rapidopack.core.application.ports.in.role.GetRoleByIdUseCase;
import com.rapidopack.rapidopack.core.application.ports.out.RoleRepositoryPort;
import com.rapidopack.rapidopack.core.domain.exception.BusinessException;
import com.rapidopack.rapidopack.core.domain.model.role.Role;

import java.util.Optional;
import java.util.UUID;

public class GetRoleByIdUseCaseImpl implements GetRoleByIdUseCase {
    private final RoleRepositoryPort roleRepositoryPort;

    public GetRoleByIdUseCaseImpl(RoleRepositoryPort roleRepositoryPort) {
        this.roleRepositoryPort = roleRepositoryPort;
    }

    @Override
    public Role getRoleById(UUID id) {
        Optional<Role> role = roleRepositoryPort.findById(id);

        return role.orElseThrow(() -> new BusinessException("role_not_found" ,"Role Not Found"));
    }
}
