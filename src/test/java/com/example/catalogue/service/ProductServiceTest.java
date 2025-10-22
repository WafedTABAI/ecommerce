package com.example.catalogue.service;

import com.example.catalogue.model.Product;
import com.example.catalogue.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void testAddProduct() {
        Product p = new Product("Souris", "pièce", 100);
        when(productRepository.save(any())).thenReturn(p);

        Product result = productService.addProduct(p);
        assertEquals("Souris", result.getName());
        verify(productRepository).save(p);
    }

    @Test
    void testUpdateProduct() {
        Product existing = new Product(1L, "Clavier", "pièce", 50);
        Product updated = new Product(null, "Clavier mécanique", "pièce", 70);

        when(productRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(productRepository.save(any())).thenReturn(updated);

        Product result = productService.updateProduct(1L, updated);
        assertEquals("Clavier mécanique", result.getName());
        assertEquals(70, result.getStockQuantity());
    }
}
