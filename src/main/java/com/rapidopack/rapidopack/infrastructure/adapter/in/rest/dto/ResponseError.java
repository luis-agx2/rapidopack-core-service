package com.rapidopack.rapidopack.infrastructure.adapter.in.rest.dto;

import java.time.LocalDateTime;

public class ResponseError {
    private final String error;
    private final String message;
    private final LocalDateTime timestamp;

    public ResponseError(Builder builder) {
        this.error = builder.error;
        this.message = builder.message;
        this.timestamp = builder.timestamp;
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

    public static Builder builder () {
        return new Builder();
    }

    public static class Builder {
        private String error;
        private String message;
        private LocalDateTime timestamp;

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

        public ResponseError build () {
            return new ResponseError(this);
        }
    }
}
