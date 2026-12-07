package com.solid.productapi.application.services.delete;

import com.solid.productapi.application.services.delete.dto.Input.DeleteProductInput;
import com.solid.productapi.application.services.delete.dto.Output.DeleteProductOutput;
import com.solid.productapi.domain.ports.out.ProductRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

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
