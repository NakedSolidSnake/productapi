package com.solid.productapi.product.domain.ports.out;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.solid.productapi.product.domain.entities.Product;

public interface ProductRepository {

    Product save(Product product);

    Product update(Product product);

    void delete(UUID id);

    Optional<Product> find(UUID id);

    List<Product> findAll();
}
