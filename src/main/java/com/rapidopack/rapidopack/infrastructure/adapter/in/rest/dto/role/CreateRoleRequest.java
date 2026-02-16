package com.rapidopack.rapidopack.infrastructure.adapter.in.rest.dto.role;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateRoleRequest {
    @NotBlank
    @Size(min = 1, max = 15)
    private String name;

    @NotBlank
    @Size(min = 1, max = 10)
    private String status;

    public CreateRoleRequest() {
    }

    public CreateRoleRequest(Builder builder) {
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

        public CreateRoleRequest build() {
            return new CreateRoleRequest(this);
        }
    }
}
