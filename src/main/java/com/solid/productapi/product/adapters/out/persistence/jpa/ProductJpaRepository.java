package com.solid.productapi.product.adapters.out.persistence.jpa;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

import com.solid.productapi.product.adapters.out.persistence.jpa.ProductMapper.ProductJpaEntity;

public interface ProductJpaRepository extends JpaRepository<ProductJpaEntity, UUID> {
}
