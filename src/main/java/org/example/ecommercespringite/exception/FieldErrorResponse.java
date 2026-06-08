package org.example.ecommercespringite.exception;

      import lombok.Builder;

    @Builder
    public record FieldErrorResponse(
            String field,
            String message
    ) {
    }


