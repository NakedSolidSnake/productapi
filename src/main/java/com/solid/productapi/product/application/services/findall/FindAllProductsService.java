package com.solid.productapi.product.application.services.findall;

import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import com.solid.productapi.product.application.ports.in.FindAllProductsInput;
import com.solid.productapi.product.application.ports.in.FindAllProductsOutput;
import com.solid.productapi.product.application.ports.in.FindAllProductsUseCase;
import com.solid.productapi.product.domain.ports.out.ProductRepository;

@Service
@Validated
public class FindAllProductsService implements FindAllProductsUseCase{

    private final ProductRepository productRepository;

    public FindAllProductsService(final ProductRepository productRepository) {
        this.productRepository = Objects.requireNonNull(productRepository);
    }

    @Override 
    public FindAllProductsOutput execute(final FindAllProductsInput input) {
        Objects.requireNonNull(input);
        return new FindAllProductsOutput(productRepository.findAll());
    }
}
