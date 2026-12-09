package com.solid.productapi.product.application.ports.in;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public interface FindAllProductsUseCase {
    FindAllProductsOutput execute(@NotNull @Valid FindAllProductsInput input);
}
