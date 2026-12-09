package com.solid.productapi.product.domain.vos;

import java.util.Objects;

public record Amount(Integer value) {

    public static final class Errors {
        public static final String AMOUNT_NEGATIVE = "Amount cannot be negative";

        private Errors() {
        }
    }

    public Amount {
        Objects.requireNonNull(value, "Value cannot be null");

        if (value < 0) {
            throw new IllegalArgumentException(Errors.AMOUNT_NEGATIVE);
        }
    }

    public static Amount of(final Integer value) {
        return new Amount(value);
    }
}
