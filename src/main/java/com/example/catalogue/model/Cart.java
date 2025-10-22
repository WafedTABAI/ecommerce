package com.example.catalogue.model;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class Cart {
    @Id @GeneratedValue
    private Long id;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CartItem> items = new ArrayList<>();

    public double getTotalAmount() {
        return items.stream()
            .mapToDouble(item -> item.getProduct().getStockQuantity() * item.getQuantity())
            .sum();
    }

    // Getters, setters
}
