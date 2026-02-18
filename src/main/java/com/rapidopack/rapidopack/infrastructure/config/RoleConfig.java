package com.rapidopack.rapidopack.infrastructure.config;

import com.rapidopack.rapidopack.core.application.ports.in.role.CreateRoleUseCase;
import com.rapidopack.rapidopack.core.application.ports.in.role.GetAllRolesUseCase;
import com.rapidopack.rapidopack.core.application.ports.in.role.GetRoleByIdUseCase;
import com.rapidopack.rapidopack.core.application.ports.in.role.UpdateRoleUseCase;
import com.rapidopack.rapidopack.core.application.ports.out.RoleRepositoryPort;
import com.rapidopack.rapidopack.core.application.usecase.role.CreateRoleUseCaseImpl;
import com.rapidopack.rapidopack.core.application.usecase.role.UpdateRoleUseCaseImpl;
import com.rapidopack.rapidopack.core.application.usecase.role.GetAllRolesUseCaseImpl;
import com.rapidopack.rapidopack.core.application.usecase.role.GetRoleByIdUseCaseImpl;
import com.rapidopack.rapidopack.core.application.usecase.role.DeleteRoleUseCaseImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RoleConfig {
    @Bean
    public CreateRoleUseCase createRoleUseCase(RoleRepositoryPort roleRepositoryPort) {
        return new CreateRoleUseCaseImpl(roleRepositoryPort);
    }

    @Bean
    public GetAllRolesUseCase getAllRolesUseCase(RoleRepositoryPort roleRepositoryPort) {
        return new GetAllRolesUseCaseImpl(roleRepositoryPort);
    }

    @Bean
    public GetRoleByIdUseCase getRoleByIdUseCase(RoleRepositoryPort roleRepositoryPort) {
        return new GetRoleByIdUseCaseImpl(roleRepositoryPort);
    }

    @Bean
    public UpdateRoleUseCase updateRoleUseCase(RoleRepositoryPort roleRepositoryPort) {
        return new UpdateRoleUseCaseImpl(roleRepositoryPort);
    }

    @Bean
    public DeleteRoleUseCaseImpl  deleteRoleUseCase(RoleRepositoryPort roleRepositoryPort) {
        return new DeleteRoleUseCaseImpl(roleRepositoryPort);
    }
}
