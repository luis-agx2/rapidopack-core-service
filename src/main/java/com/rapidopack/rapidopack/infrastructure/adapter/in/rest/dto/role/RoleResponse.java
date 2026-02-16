package com.rapidopack.rapidopack.infrastructure.adapter.in.rest.dto.role;

import java.util.UUID;

public class RoleResponse {
    private final UUID id;
    private final String name;
    private final String status;

    public RoleResponse(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.status = builder.status;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private UUID id;
        private String name;
        private String status;

        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public RoleResponse build() {
            return new RoleResponse(this);
        }
    }
}
