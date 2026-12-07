package com.solid.productapi.application.services.findall;

import com.solid.productapi.application.services.findall.dto.Input.FindAllProductsInput;
import com.solid.productapi.application.services.findall.dto.Output.FindAllProductsOutput;
import com.solid.productapi.domain.ports.out.ProductRepository;
import java.util.Objects;

public class FindAllProductsService {

    private final ProductRepository productRepository;

    public FindAllProductsService(final ProductRepository productRepository) {
        this.productRepository = Objects.requireNonNull(productRepository);
    }

    public FindAllProductsOutput execute(final FindAllProductsInput input) {
        Objects.requireNonNull(input);
        return new FindAllProductsOutput(productRepository.findAll());
    }
}
