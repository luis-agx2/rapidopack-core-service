package com.rapidopack.rapidopack.infrastructure.adapter.in.rest.dto.role;

import jakarta.validation.constraints.Size;

public class UpdateRoleRequest {
    @Size(min = 3, max = 15)
    private String name;

    @Size(min = 3, max = 10)
    private String status;

    public UpdateRoleRequest() {
    }

    public UpdateRoleRequest(Builder builder) {
        this.name = builder.name;
        this.status = builder.status;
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
        private String name;
        private String status;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public UpdateRoleRequest build() {
            return new UpdateRoleRequest(this);
        }
    }
}
