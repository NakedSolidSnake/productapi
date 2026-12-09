package com.solid.productapi.product.application.services.create.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record CreateProductInput(
        @NotBlank(message = "name is required") String name,
        @NotNull(message = "price is required")
        @DecimalMin(value = "0.0", message = "price cannot be negative")
        BigDecimal price,
        @NotNull(message = "amount is required")
        @Min(value = 0, message = "amount cannot be negative")
        Integer amount) {
}
