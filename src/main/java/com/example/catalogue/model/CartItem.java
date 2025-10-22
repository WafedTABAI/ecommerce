package com.example.catalogue.model;

import jakarta.persistence.*;

@Entity
public class CartItem {
    @Id @GeneratedValue
    private Long id;

    @ManyToOne
    private Product product;

    private int quantity;

    // Getters, setters
}
