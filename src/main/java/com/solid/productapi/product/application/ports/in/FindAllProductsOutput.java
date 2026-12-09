package com.solid.productapi.product.application.ports.in;

import java.util.List;

import com.solid.productapi.product.domain.entities.Product;

public record FindAllProductsOutput(List<Product> products) {
}
