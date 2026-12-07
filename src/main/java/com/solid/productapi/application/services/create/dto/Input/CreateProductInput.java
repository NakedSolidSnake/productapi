package com.solid.productapi.application.services.create.dto.Input;

import com.solid.productapi.domain.vos.Amount;
import com.solid.productapi.domain.vos.Name;
import com.solid.productapi.domain.vos.Price;
import jakarta.validation.constraints.NotNull;

public record CreateProductInput(
        @NotNull Name name,
        @NotNull Price price,
        @NotNull Amount amount) {
}
