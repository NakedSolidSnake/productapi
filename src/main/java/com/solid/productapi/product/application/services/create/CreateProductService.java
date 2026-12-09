package com.solid.productapi.product.application.services.create;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import com.solid.productapi.product.application.services.create.dto.CreateProductInput;
import com.solid.productapi.product.application.services.create.dto.CreateProductOutput;
import com.solid.productapi.product.domain.entities.Product;
import com.solid.productapi.product.domain.ports.out.ProductRepository;
import com.solid.productapi.product.domain.vos.Amount;
import com.solid.productapi.product.domain.vos.Name;
import com.solid.productapi.product.domain.vos.Price;

@Service
@Validated
public class CreateProductService {

    private final ProductRepository productRepository;

    public CreateProductService(final ProductRepository productRepository) {
        this.productRepository = Objects.requireNonNull(productRepository);
    }

    public CreateProductOutput execute(@NotNull @Valid final CreateProductInput input) {
        Objects.requireNonNull(input);
        final Product product = Product.create(
                Name.of(input.name()),
                Price.of(input.price()),
                Amount.of(input.amount()));
        return new CreateProductOutput(productRepository.save(product));
    }
}
