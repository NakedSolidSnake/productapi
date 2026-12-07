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
import com.solid.productapi.domain.vos.Amount;
import com.solid.productapi.domain.vos.Name;
import com.solid.productapi.domain.vos.Price;
import java.net.URI;
import java.util.List;
import java.util.UUID;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
            @Valid @RequestBody final ProductRequest request) {
        final Product product = createProductService.execute(request.toCreateInput()).product();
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
            @Valid @RequestBody final ProductRequest request) {
        final Product product = updateProductService
                .execute(request.toUpdateInput(id))
                .product();
        return ProductResponse.from(product);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable final UUID id) {
        deleteProductService.execute(new DeleteProductInput(id));
        return ResponseEntity.noContent().build();
    }

    public record ProductRequest(
            @NotBlank(message = "name is required") String name,
            @NotNull(message = "price is required")
            @DecimalMin(value = "0.0", message = "price cannot be negative")
            java.math.BigDecimal price,
            @NotNull(message = "amount is required")
            @Min(value = 0, message = "amount cannot be negative")
            Integer amount) {

        private CreateProductInput toCreateInput() {
            return new CreateProductInput(Name.of(name), Price.of(price), Amount.of(amount));
        }

        private UpdateProductInput toUpdateInput(final UUID id) {
            return new UpdateProductInput(id, Name.of(name), Price.of(price), Amount.of(amount));
        }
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
