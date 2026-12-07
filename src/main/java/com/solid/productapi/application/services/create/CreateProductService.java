package com.solid.productapi.application.services.create;

import com.solid.productapi.application.services.create.dto.Input.CreateProductInput;
import com.solid.productapi.application.services.create.dto.Output.CreateProductOutput;
import com.solid.productapi.domain.entities.Product;
import com.solid.productapi.domain.ports.out.ProductRepository;
import java.util.Objects;

public class CreateProductService {

    private final ProductRepository productRepository;

    public CreateProductService(final ProductRepository productRepository) {
        this.productRepository = Objects.requireNonNull(productRepository);
    }

    public CreateProductOutput execute(final CreateProductInput input) {
        Objects.requireNonNull(input);
        final Product product = Product.create(input.name(), input.price(), input.amount());
        return new CreateProductOutput(productRepository.save(product));
    }
}
