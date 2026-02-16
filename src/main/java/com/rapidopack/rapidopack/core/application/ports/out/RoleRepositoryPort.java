package com.rapidopack.rapidopack.core.application.ports.out;

import com.rapidopack.rapidopack.core.domain.model.role.Role;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RoleRepositoryPort {
    List<Role> findAll();

    Optional<Role> findById(UUID id);

    Optional<Role> findByName(String name);

    Role save(Role role);

    Role update(Role role);

    void deleteById(UUID id);
}
