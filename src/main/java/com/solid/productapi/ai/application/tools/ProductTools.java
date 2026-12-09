package com.solid.productapi.ai.application.tools;

import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import com.solid.productapi.product.application.ports.in.FindAllProductsInput;
import com.solid.productapi.product.application.ports.in.FindAllProductsOutput;
import com.solid.productapi.product.application.ports.in.FindAllProductsUseCase;
import com.solid.productapi.product.domain.entities.Product;

@Component
public class ProductTools {

    private final FindAllProductsUseCase useCase;

    public ProductTools(final FindAllProductsUseCase useCase) {
        this.useCase = useCase;
    }

    @Tool(description = "Find products by name. Use an empty name to list all products.")
    public List<ProductResult> findProducts(final String name) {
        final String searchTerm = name == null ? "" : name.trim().toLowerCase(Locale.ROOT);

        FindAllProductsOutput output = useCase.execute(new FindAllProductsInput());

        
        return output.products ().stream()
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
