package com.solid.productapi.application.services.create.dto.Input;

import com.solid.productapi.domain.vos.Amount;
import com.solid.productapi.domain.vos.Name;
import com.solid.productapi.domain.vos.Price;

public record CreateProductInput(Name name, Price price, Amount amount) {
}
