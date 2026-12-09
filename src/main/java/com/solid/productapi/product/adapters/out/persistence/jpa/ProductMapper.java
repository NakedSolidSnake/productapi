package com.solid.productapi.product.adapters.out.persistence.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.util.UUID;
import org.springframework.stereotype.Component;

import com.solid.productapi.product.domain.entities.Product;
import com.solid.productapi.product.domain.vos.Amount;
import com.solid.productapi.product.domain.vos.Name;
import com.solid.productapi.product.domain.vos.Price;

@Component
public class ProductMapper {

    @Entity
    @Table(name = "products")
    public static class ProductJpaEntity {

        @Id
        private UUID id;

        @Column(nullable = false)
        private String name;

        @Column(nullable = false, precision = 19, scale = 2)
        private BigDecimal price;

        @Column(nullable = false)
        private Integer amount;

        protected ProductJpaEntity() {
            // Required by JPA.
        }

        public ProductJpaEntity(
                final UUID id,
                final String name,
                final BigDecimal price,
                final Integer amount) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.amount = amount;
        }

        public UUID getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public BigDecimal getPrice() {
            return price;
        }

        public Integer getAmount() {
            return amount;
        }
    }

    public ProductJpaEntity toEntity(final Product product) {
        return new ProductJpaEntity(
                product.id(),
                product.name().value(),
                product.price().value(),
                product.amount().value());
    }

    public Product toDomain(final ProductJpaEntity entity) {
        return Product.reconstitute(
                entity.getId(),
                Name.of(entity.getName()),
                Price.of(entity.getPrice()),
                Amount.of(entity.getAmount()));
    }
}
