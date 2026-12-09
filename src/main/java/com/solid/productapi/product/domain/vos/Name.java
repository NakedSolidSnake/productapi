package com.solid.productapi.product.domain.vos;

import java.util.Objects;

public record Name(String value) {

    public static final class Errors {
        public static final String NAME_EMPTY = "Name is empty";

        private Errors() {
        }
    }

    public Name {
        Objects.requireNonNull(value, "Value cannot be null");

        if (value.isBlank()) {
            throw new IllegalArgumentException(Errors.NAME_EMPTY);
        }
    }

    public static Name of(final String value) {
        return new Name(value);
    }
}
