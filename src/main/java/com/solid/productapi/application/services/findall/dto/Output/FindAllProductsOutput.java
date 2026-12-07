package com.solid.productapi.application.services.findall.dto.Output;

import com.solid.productapi.domain.entities.Product;
import java.util.List;

public record FindAllProductsOutput(List<Product> products) {
}
