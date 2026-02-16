package com.rapidopack.rapidopack.core.domain.model.role;

public enum StatusRole {
    ACTIVE("ACTIVE", "Rol con acceso total"),
    INACTIVE("INACTIVE", "Rol deshabilitado temporalmente");

    private final String code;
    private final String description;

    StatusRole(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }
}
