package com.rapidopack.rapidopack.infrastructure.adapter.in.rest.dto;

public class FieldError {
    private final String field;
    private final String message;
    private final String error;

    public FieldError(Builder builder) {
        this.field = builder.field;
        this.message = builder.message;
        this.error = builder.error;
    }

    public String getField() {
        return field;
    }

    public String getMessage() {
        return message;
    }

    public String getError() {
        return error;
    }

    public static Builder builder () {
        return new Builder();
    }

    public static class Builder {
        private String field;
        private String message;
        private String error;

        public Builder field(String field) {
            this.field = field;
            return this;
        }

        public Builder message(String message) {
            this.message = message;
            return this;
        }

        public Builder error(String error) {
            this.error = error;
            return this;
        }

        public FieldError build() {
            return new FieldError(this);
        }
    }
}
