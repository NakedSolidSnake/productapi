package com.solid.productapi.domain.ports.out;

import com.solid.productapi.domain.entities.Product;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepository {

    Product save(Product product);

    Product update(Product product);

    void delete(UUID id);

    Optional<Product> find(UUID id);

    List<Product> findAll();
}
