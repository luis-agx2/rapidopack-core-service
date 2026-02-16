package com.rapidopack.rapidopack.infrastructure.adapter.in.rest.dto;

import java.time.LocalDateTime;
import java.util.List;

public class ValidationResponseError {
    private final String error;
    private final String message;
    private final LocalDateTime timestamp;
    private final List<FieldError> fields;

    public ValidationResponseError(Builder builder) {
        this.error = builder.error;
        this.message = builder.message;
        this.timestamp = builder.timestamp;
        this.fields = builder.fields;
    }

    public String getError() {
        return error;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public List<FieldError> getFields() {
        return fields;
    }

    public static Builder builder () {
        return new Builder();
    }

    public static class Builder {
        private String error;
        private String message;
        private LocalDateTime timestamp;
        private List<FieldError> fields;

        public Builder error(String error) {
            this.error = error;
            return this;
        }

        public Builder message(String message) {
            this.message = message;
            return this;
        }

        public Builder timestamp(LocalDateTime timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        public Builder fields(List<FieldError> fields) {
            this.fields = fields;
            return this;
        }

        public ValidationResponseError build() {
            return new ValidationResponseError(this);
        }
    }
}
