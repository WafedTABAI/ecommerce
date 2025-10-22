package com.example.catalogue.model;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class Category {
    @Id @GeneratedValue
    private Long id;

    private String name;

    @OneToMany(cascade = CascadeType.ALL)
    private List<Category> subCategories = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL)
    private List<Product> products = new ArrayList<>();

    // Getters, setters, equals, hashCode
}
