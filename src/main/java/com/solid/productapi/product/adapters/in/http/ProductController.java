package com.solid.productapi.product.adapters.in.http;

import java.net.URI;
import java.util.List;
import java.util.UUID;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.solid.productapi.product.application.ports.in.FindAllProductsInput;
import com.solid.productapi.product.application.services.create.CreateProductService;
import com.solid.productapi.product.application.services.create.dto.CreateProductInput;
import com.solid.productapi.product.application.services.delete.DeleteProductService;
import com.solid.productapi.product.application.services.delete.dto.DeleteProductInput;
import com.solid.productapi.product.application.services.findall.FindAllProductsService;
import com.solid.productapi.product.application.services.update.UpdateProductService;
import com.solid.productapi.product.application.services.update.dto.UpdateProductInput;
import com.solid.productapi.product.domain.entities.Product;

@RestController
@RequestMapping("/products")
@SecurityRequirement(name = "bearerAuth")
public class ProductController {

    private final CreateProductService createProductService;
    private final DeleteProductService deleteProductService;
    private final FindAllProductsService findAllProductsService;
    private final UpdateProductService updateProductService;

    public ProductController(
            final CreateProductService createProductService,
            final DeleteProductService deleteProductService,
            final FindAllProductsService findAllProductsService,
            final UpdateProductService updateProductService) {
        this.createProductService = createProductService;
        this.deleteProductService = deleteProductService;
        this.findAllProductsService = findAllProductsService;
        this.updateProductService = updateProductService;
    }

    @PostMapping
    public ResponseEntity<ProductResponse> create(
            @Valid @RequestBody final CreateProductInput request) {
        final Product product = createProductService.execute(request).product();
        return ResponseEntity.created(URI.create("/products/" + product.id()))
                .body(ProductResponse.from(product));
    }

    @GetMapping
    public List<ProductResponse> findAll() {
        return findAllProductsService.execute(new FindAllProductsInput()).products().stream()
                .map(ProductResponse::from)
                .toList();
    }

    @PutMapping("/{id}")
    public ProductResponse update(
            @PathVariable final UUID id,
            @Valid @RequestBody final UpdateProductInput request) {
        final Product product = updateProductService
                .execute(new UpdateProductInput(id, request.name(), request.price(), request.amount()))
                .product();
        return ProductResponse.from(product);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable final UUID id) {
        deleteProductService.execute(new DeleteProductInput(id));
        return ResponseEntity.noContent().build();
    }

    public record ProductResponse(UUID id, String name, java.math.BigDecimal price, Integer amount) {

        private static ProductResponse from(final Product product) {
            return new ProductResponse(
                    product.id(),
                    product.name().value(),
                    product.price().value(),
                    product.amount().value());
        }
    }
}
