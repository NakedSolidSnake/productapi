package com.solid.productapi.product.application.services.update;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import com.solid.productapi.product.application.services.update.dto.UpdateProductInput;
import com.solid.productapi.product.application.services.update.dto.UpdateProductOutput;
import com.solid.productapi.product.domain.entities.Product;
import com.solid.productapi.product.domain.ports.out.ProductRepository;
import com.solid.productapi.product.domain.vos.Amount;
import com.solid.productapi.product.domain.vos.Name;
import com.solid.productapi.product.domain.vos.Price;

@Service
@Validated
public class UpdateProductService {

    private final ProductRepository productRepository;

    public UpdateProductService(final ProductRepository productRepository) {
        this.productRepository = Objects.requireNonNull(productRepository);
    }

    public UpdateProductOutput execute(@NotNull @Valid final UpdateProductInput input) {
        Objects.requireNonNull(input);
        Objects.requireNonNull(input.id());
        final Product product = Product.reconstitute(
                input.id(),
                Name.of(input.name()),
                Price.of(input.price()),
                Amount.of(input.amount()));
        return new UpdateProductOutput(productRepository.update(product));
    }
}
