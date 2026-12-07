package com.solid.productapi.application.services.update;

import com.solid.productapi.application.services.update.dto.Input.UpdateProductInput;
import com.solid.productapi.application.services.update.dto.Output.UpdateProductOutput;
import com.solid.productapi.domain.entities.Product;
import com.solid.productapi.domain.ports.out.ProductRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class UpdateProductService {

    private final ProductRepository productRepository;

    public UpdateProductService(final ProductRepository productRepository) {
        this.productRepository = Objects.requireNonNull(productRepository);
    }

    public UpdateProductOutput execute(@NotNull @Valid final UpdateProductInput input) {
        Objects.requireNonNull(input);
        final Product product = Product.reconstitute(
                input.id(), input.name(), input.price(), input.amount());
        return new UpdateProductOutput(productRepository.update(product));
    }
}
