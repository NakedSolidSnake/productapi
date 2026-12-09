package com.solid.productapi.product.domain.vos;

import java.math.BigDecimal;
import java.util.Objects;

public record Price(BigDecimal value) {

    public static final class Errors {
        public static final String PRICE_NEGATIVE = "Price cannot be negative";

        private Errors() {
        }
    }

    public Price {
        Objects.requireNonNull(value, "Value cannot be null");

        if (value.signum() < 0) {
            throw new IllegalArgumentException(Errors.PRICE_NEGATIVE);
        }
    }

    public static Price of(final BigDecimal value) {
        return new Price(value);
    }
}
