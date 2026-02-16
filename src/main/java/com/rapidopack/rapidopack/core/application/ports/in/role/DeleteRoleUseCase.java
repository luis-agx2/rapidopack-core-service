package com.rapidopack.rapidopack.core.application.ports.in.role;

import java.util.UUID;

public interface DeleteRoleUseCase {
    void deleteRoleById(UUID id);
}
