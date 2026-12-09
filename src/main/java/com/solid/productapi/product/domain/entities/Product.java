package com.solid.productapi.product.domain.entities;

import java.util.Objects;
import java.util.UUID;

import com.solid.productapi.product.domain.vos.Amount;
import com.solid.productapi.product.domain.vos.Name;
import com.solid.productapi.product.domain.vos.Price;

public class Product
{

    private final UUID id;
    private final Name name;
    private final Price price;
    private final Amount amount;

    private Product(
            final UUID id,
            final Name name,
            final Price price,
            final Amount amount) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.amount = amount;
    }

    public static Product create(
            final Name name,
            final Price price,
            final Amount amount) {
        return new Product(UUID.randomUUID(), name, price, amount);
    }

    public static Product reconstitute(
            final UUID id,
            final Name name,
            final Price price,
            final Amount amount) {
        return new Product(
                Objects.requireNonNull(id),
                name,
                price,
                amount);
    }

    public UUID id() {
        return id;
    }

    public Name name() {
        return name;
    }

    public Price price() {
        return price;
    }

    public Amount amount() {
        return amount;
    }
}
