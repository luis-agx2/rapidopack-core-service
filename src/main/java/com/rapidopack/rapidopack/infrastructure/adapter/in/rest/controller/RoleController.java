package com.rapidopack.rapidopack.infrastructure.adapter.in.rest.controller;

import com.rapidopack.rapidopack.core.application.ports.in.role.CreateRoleUseCase;
import com.rapidopack.rapidopack.core.application.ports.in.role.GetAllRolesUseCase;
import com.rapidopack.rapidopack.core.application.ports.in.role.GetRoleByIdUseCase;
import com.rapidopack.rapidopack.core.application.ports.in.role.DeleteRoleUseCase;
import com.rapidopack.rapidopack.core.application.ports.in.role.UpdateRoleUseCase;
import com.rapidopack.rapidopack.core.domain.model.role.Role;
import com.rapidopack.rapidopack.infrastructure.adapter.in.rest.dto.role.CreateRoleRequest;
import com.rapidopack.rapidopack.infrastructure.adapter.in.rest.dto.role.RoleResponse;
import com.rapidopack.rapidopack.infrastructure.adapter.in.rest.dto.role.UpdateRoleRequest;
import com.rapidopack.rapidopack.infrastructure.adapter.in.rest.mapper.RoleRestMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/roles")
public class RoleController {
    private final CreateRoleUseCase createRoleUseCase;
    private final GetAllRolesUseCase getAllRolesUseCase;
    private final GetRoleByIdUseCase getRoleByIdUseCase;
    private final UpdateRoleUseCase updateRoleUseCase;
    private final DeleteRoleUseCase deleteRoleUseCase;

    public RoleController(CreateRoleUseCase createRoleUseCase,
                          GetAllRolesUseCase getAllRolesUseCase,
                          GetRoleByIdUseCase getRoleByIdUseCase,
                          UpdateRoleUseCase updateRoleUseCase,
                          DeleteRoleUseCase deleteRoleUseCase) {
        this.createRoleUseCase = createRoleUseCase;
        this.getAllRolesUseCase = getAllRolesUseCase;
        this.getRoleByIdUseCase = getRoleByIdUseCase;
        this.updateRoleUseCase = updateRoleUseCase;
        this.deleteRoleUseCase = deleteRoleUseCase;
    }

    @GetMapping
    public ResponseEntity<List<RoleResponse>> getAllRoles() {
        List<Role> roles = getAllRolesUseCase.getAllRoles();

        return ResponseEntity.status(HttpStatus.OK)
                .body(RoleRestMapper.toResponse(roles));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RoleResponse> getRoleById(@PathVariable UUID id) {
        Role role = getRoleByIdUseCase.getRoleById(id);

        return ResponseEntity.status(HttpStatus.OK)
                .body(RoleRestMapper.toResponse(role));
    }

    @PostMapping
    public ResponseEntity<RoleResponse> createRole(@Valid @RequestBody CreateRoleRequest request) {
        Role roleToCreate = RoleRestMapper.toDomain(request);

        Role createdRole = this.createRoleUseCase.create(roleToCreate);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(RoleRestMapper.toResponse(createdRole));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RoleResponse> updateById(@PathVariable UUID id, @Valid @RequestBody UpdateRoleRequest request) {
        Role roleExisting = getRoleByIdUseCase.getRoleById(id);
        Role roleToUpdate = RoleRestMapper.toDomain(request, roleExisting);

        Role updatedRole = this.updateRoleUseCase.updateRole(roleToUpdate);

        return ResponseEntity.ok(RoleRestMapper.toResponse(updatedRole));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<RoleResponse> deleteRoleById(@PathVariable UUID id) {
        deleteRoleUseCase.deleteRoleById(id);

        return ResponseEntity.noContent().build();
    }
}
