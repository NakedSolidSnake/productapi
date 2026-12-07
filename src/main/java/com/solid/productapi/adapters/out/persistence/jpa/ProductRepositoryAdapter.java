package com.solid.productapi.adapters.out.persistence.jpa;

import com.solid.productapi.adapters.out.persistence.jpa.ProductMapper.ProductJpaEntity;
import com.solid.productapi.domain.entities.Product;
import com.solid.productapi.domain.ports.out.ProductRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Component;

@Component
public class ProductRepositoryAdapter implements ProductRepository {

    private final ProductJpaRepository productJpaRepository;
    private final ProductMapper productMapper;

    public ProductRepositoryAdapter(
            final ProductJpaRepository productJpaRepository,
            final ProductMapper productMapper) {
        this.productJpaRepository = productJpaRepository;
        this.productMapper = productMapper;
    }

    @Override
    public Product save(final Product product) {
        final ProductJpaEntity entity = productJpaRepository.save(productMapper.toEntity(product));
        return productMapper.toDomain(entity);
    }

    @Override
    public Product update(final Product product) {
        final ProductJpaEntity entity = productJpaRepository.save(productMapper.toEntity(product));
        return productMapper.toDomain(entity);
    }

    @Override
    public void delete(final UUID id) {
        productJpaRepository.deleteById(id);
    }

    @Override
    public Optional<Product> find(final UUID id) {
        return productJpaRepository.findById(id).map(productMapper::toDomain);
    }

    @Override
    public List<Product> findAll() {
        return productJpaRepository.findAll().stream()
                .map(productMapper::toDomain)
                .toList();
    }
}
