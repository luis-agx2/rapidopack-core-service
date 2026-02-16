package com.rapidopack.rapidopack.core.domain.model.role;

import java.util.Objects;
import java.util.UUID;

public class Role {
    private final UUID id;
    private final String name;
    private final StatusRole status;

    public Role(Builder builder) {
        this.id = Objects.requireNonNullElseGet(builder.id, UUID::randomUUID);
        this.name = builder.name;
        this.status = builder.status;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public StatusRole getStatus() {
        return status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private UUID id;
        private String name;
        private StatusRole status;

        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder status(StatusRole status) {
            this.status = status;
            return this;
        }

        public Role build() {
            return new Role(this);
        }
    }
}
