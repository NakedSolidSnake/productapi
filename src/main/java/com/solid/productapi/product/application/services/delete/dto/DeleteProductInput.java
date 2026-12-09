package com.solid.productapi.product.application.services.delete.dto;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record DeleteProductInput(@NotNull UUID id) {
}
