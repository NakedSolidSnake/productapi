package com.solid.productapi.application.tools;

import com.solid.productapi.domain.entities.Product;
import com.solid.productapi.domain.ports.out.ProductRepository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
public class ProductTools {

    private final ProductRepository productRepository;

    public ProductTools(final ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Tool(description = "Find products by name. Use an empty name to list all products.")
    public List<ProductResult> findProducts(final String name) {
        final String searchTerm = name == null ? "" : name.trim().toLowerCase(Locale.ROOT);
        return productRepository.findAll().stream()
                .filter(product -> searchTerm.isEmpty()
                        || product.name().value().toLowerCase(Locale.ROOT).contains(searchTerm))
                .map(ProductResult::from)
                .toList();
    }

    public record ProductResult(
            UUID id,
            String name,
            BigDecimal price,
            Integer amount) {

        private static ProductResult from(final Product product) {
            return new ProductResult(
                    product.id(),
                    product.name().value(),
                    product.price().value(),
                    product.amount().value());
        }
    }
}
