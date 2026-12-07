package com.solid.productapi.application.services.update.dto.Input;

import com.solid.productapi.domain.vos.Amount;
import com.solid.productapi.domain.vos.Name;
import com.solid.productapi.domain.vos.Price;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record UpdateProductInput(
        @NotNull UUID id,
        @NotNull Name name,
        @NotNull Price price,
        @NotNull Amount amount) {
}
