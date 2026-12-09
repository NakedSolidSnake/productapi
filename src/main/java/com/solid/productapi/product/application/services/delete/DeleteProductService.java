package com.solid.productapi.product.application.services.delete;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import com.solid.productapi.product.application.services.delete.dto.DeleteProductInput;
import com.solid.productapi.product.application.services.delete.dto.DeleteProductOutput;
import com.solid.productapi.product.domain.ports.out.ProductRepository;

@Service
@Validated
public class DeleteProductService {

    private final ProductRepository productRepository;

    public DeleteProductService(final ProductRepository productRepository) {
        this.productRepository = Objects.requireNonNull(productRepository);
    }

    public DeleteProductOutput execute(@NotNull @Valid final DeleteProductInput input) {
        Objects.requireNonNull(input);
        productRepository.delete(input.id());
        return new DeleteProductOutput(input.id());
    }
}
