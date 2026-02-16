package com.rapidopack.rapidopack.infrastructure.adapter.out.persistence;

import com.rapidopack.rapidopack.core.application.ports.out.RoleRepositoryPort;
import com.rapidopack.rapidopack.core.domain.model.role.Role;
import com.rapidopack.rapidopack.infrastructure.adapter.out.persistence.entity.RoleEntity;
import com.rapidopack.rapidopack.infrastructure.adapter.out.persistence.jpa.JpaRoleRepository;
import com.rapidopack.rapidopack.infrastructure.adapter.out.persistence.mapper.RolePersistenceMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class RolePersistenceAdapter implements RoleRepositoryPort {
    private final JpaRoleRepository jpaRoleRepository;

    public RolePersistenceAdapter(JpaRoleRepository jpaRoleRepository) {
        this.jpaRoleRepository = jpaRoleRepository;
    }


    @Override
    public List<Role> findAll() {
        return RolePersistenceMapper.toDomainList(jpaRoleRepository.findAll());
    }

    @Override
    public Optional<Role> findById(UUID id) {
        return jpaRoleRepository.findById(id)
                .map(RolePersistenceMapper::toDomain);
    }

    @Override
    public Optional<Role> findByName(String name) {
        return jpaRoleRepository.findByName(name)
                .map(RolePersistenceMapper::toDomain);
    }

    @Override
    public Role save(Role role) {
        RoleEntity roleToCreate = RolePersistenceMapper.toEntity(role);

        RoleEntity createdRole = jpaRoleRepository.save(roleToCreate);

        return RolePersistenceMapper.toDomain(createdRole);
    }

    @Override
    public Role update(Role role) {
        RoleEntity roleToUpdate = RolePersistenceMapper.toEntity(role);

        RoleEntity updatedRole = jpaRoleRepository.save(roleToUpdate);

        return RolePersistenceMapper.toDomain(updatedRole);
    }

    @Override
    public void deleteById(UUID id) {
        jpaRoleRepository.deleteById(id);
    }
}
