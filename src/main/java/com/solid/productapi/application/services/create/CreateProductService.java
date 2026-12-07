package com.solid.productapi.application.services.create;

import com.solid.productapi.application.services.create.dto.Input.CreateProductInput;
import com.solid.productapi.application.services.create.dto.Output.CreateProductOutput;
import com.solid.productapi.domain.entities.Product;
import com.solid.productapi.domain.ports.out.ProductRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class CreateProductService {

    private final ProductRepository productRepository;

    public CreateProductService(final ProductRepository productRepository) {
        this.productRepository = Objects.requireNonNull(productRepository);
    }

    public CreateProductOutput execute(@NotNull @Valid final CreateProductInput input) {
        Objects.requireNonNull(input);
        final Product product = Product.create(input.name(), input.price(), input.amount());
        return new CreateProductOutput(productRepository.save(product));
    }
}
