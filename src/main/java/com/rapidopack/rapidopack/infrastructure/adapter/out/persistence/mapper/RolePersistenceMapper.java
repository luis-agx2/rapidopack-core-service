package com.rapidopack.rapidopack.infrastructure.adapter.out.persistence.mapper;

import com.rapidopack.rapidopack.core.domain.model.role.Role;
import com.rapidopack.rapidopack.core.domain.model.role.StatusRole;
import com.rapidopack.rapidopack.infrastructure.adapter.out.persistence.entity.RoleEntity;

import java.util.List;

public class RolePersistenceMapper {
    public static List<Role> toDomainList(List<RoleEntity> roles) {
        return roles.stream()
                .map(RolePersistenceMapper::toDomain)
                .toList();
    }

    public static RoleEntity toEntity(Role role) {
        return RoleEntity.builder()
                .id(role.getId())
                .name(role.getName())
                .status(role.getStatus().toString())
                .build();
    }

    public static Role toDomain(RoleEntity roleEntity) {
        return Role.builder()
                .id(roleEntity.getId())
                .name(roleEntity.getName())
                .status(StatusRole.valueOf(roleEntity.getStatus()))
                .build();
    }
}
