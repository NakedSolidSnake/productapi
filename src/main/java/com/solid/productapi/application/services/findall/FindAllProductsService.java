package com.solid.productapi.application.services.findall;

import com.solid.productapi.application.services.findall.dto.Input.FindAllProductsInput;
import com.solid.productapi.application.services.findall.dto.Output.FindAllProductsOutput;
import com.solid.productapi.domain.ports.out.ProductRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class FindAllProductsService {

    private final ProductRepository productRepository;

    public FindAllProductsService(final ProductRepository productRepository) {
        this.productRepository = Objects.requireNonNull(productRepository);
    }

    public FindAllProductsOutput execute(@NotNull @Valid final FindAllProductsInput input) {
        Objects.requireNonNull(input);
        return new FindAllProductsOutput(productRepository.findAll());
    }
}
