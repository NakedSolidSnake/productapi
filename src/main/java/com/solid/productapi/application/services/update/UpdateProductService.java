package com.solid.productapi.application.services.update;

import com.solid.productapi.application.services.update.dto.Input.UpdateProductInput;
import com.solid.productapi.application.services.update.dto.Output.UpdateProductOutput;
import com.solid.productapi.domain.entities.Product;
import com.solid.productapi.domain.ports.out.ProductRepository;
import java.util.Objects;

public class UpdateProductService {

    private final ProductRepository productRepository;

    public UpdateProductService(final ProductRepository productRepository) {
        this.productRepository = Objects.requireNonNull(productRepository);
    }

    public UpdateProductOutput execute(final UpdateProductInput input) {
        Objects.requireNonNull(input);
        final Product product = Product.reconstitute(
                input.id(), input.name(), input.price(), input.amount());
        return new UpdateProductOutput(productRepository.update(product));
    }
}
