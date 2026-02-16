package com.rapidopack.rapidopack.infrastructure.adapter.in.rest.mapper;

import com.rapidopack.rapidopack.core.domain.exception.BusinessException;
import com.rapidopack.rapidopack.core.domain.model.role.Role;
import com.rapidopack.rapidopack.core.domain.model.role.StatusRole;
import com.rapidopack.rapidopack.infrastructure.adapter.in.rest.dto.role.CreateRoleRequest;
import com.rapidopack.rapidopack.infrastructure.adapter.in.rest.dto.role.RoleResponse;
import com.rapidopack.rapidopack.infrastructure.adapter.in.rest.dto.role.UpdateRoleRequest;

import java.util.List;
import java.util.Optional;

public class RoleRestMapper {
    public static Role toDomain(CreateRoleRequest request) {
        return Role.builder()
                .id(null)
                .name(request.getName().toUpperCase())
                .status(convertStatusRole(request.getStatus()))
                .build();
    }

    public static Role toDomain(UpdateRoleRequest request, Role role) {
        return Role.builder()
                .id(role.getId())
                .name(Optional.ofNullable(request.getName())
                        .map(String::toUpperCase)
                        .orElseGet(role::getName))
                .status(Optional.ofNullable(request.getStatus())
                        .map(String::toUpperCase)
                        .map(RoleRestMapper::convertStatusRole)
                        .orElseGet(role::getStatus)
                ).build();
    }

    public static List<RoleResponse> toResponse(List<Role> roles) {
        return roles.stream()
                .map(RoleRestMapper::toResponse)
                .toList();
    }

    public static RoleResponse toResponse(Role role) {
        return RoleResponse.builder()
                .id(role.getId())
                .name(role.getName())
                .status(role.getStatus().toString())
                .build();
    }

    private static StatusRole convertStatusRole(String status) {
        try {
            return  StatusRole.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new BusinessException("status_not_found", "Role status not found");
        }
    }
}
