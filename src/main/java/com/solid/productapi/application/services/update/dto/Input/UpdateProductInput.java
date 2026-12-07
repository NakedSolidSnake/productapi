package com.solid.productapi.application.services.update.dto.Input;

import com.solid.productapi.domain.vos.Amount;
import com.solid.productapi.domain.vos.Name;
import com.solid.productapi.domain.vos.Price;
import java.util.UUID;

public record UpdateProductInput(UUID id, Name name, Price price, Amount amount) {
}
