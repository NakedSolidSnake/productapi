package com.solid.productapi.adapters.in.web;

import com.solid.productapi.application.services.create.CreateProductService;
import com.solid.productapi.application.services.create.dto.Input.CreateProductInput;
import com.solid.productapi.application.services.delete.DeleteProductService;
import com.solid.productapi.application.services.delete.dto.Input.DeleteProductInput;
import com.solid.productapi.application.services.findall.FindAllProductsService;
import com.solid.productapi.application.services.findall.dto.Input.FindAllProductsInput;
import com.solid.productapi.application.services.update.UpdateProductService;
import com.solid.productapi.application.services.update.dto.Input.UpdateProductInput;
import com.solid.productapi.domain.entities.Product;
import java.net.URI;
import java.util.List;
import java.util.UUID;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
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
