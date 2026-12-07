package com.solid.productapi.application.services.delete.dto.Input;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record DeleteProductInput(@NotNull UUID id) {
}
