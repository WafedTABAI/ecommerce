package com.example.catalogue.model;

import jakarta.persistence.*;

@Entity
public class Product {
    @Id @GeneratedValue
    private Long id;

    private String name;
    private String unit;
    private int stockQuantity;

    // Getters, setters, equals, hashCode
}
