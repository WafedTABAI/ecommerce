package com.example.catalogue.service;

import com.example.catalogue.model.*;
import com.example.catalogue.repository.CartRepository;
import com.example.catalogue.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CartServiceTest {

    @Mock
    private CartRepository cartRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private CartService cartService;

    @Test
    void testCreateCart() {
        Cart cart = new Cart();
        when(cartRepository.save(any())).thenReturn(cart);

        Cart result = cartService.createCart();
        assertNotNull(result);
        verify(cartRepository).save(any());
    }

    @Test
    void testAddProductToCart() {
        Cart cart = new Cart();
        cart.setId(1L);

        Product product = new Product();
        product.setId(2L);
        product.setName("Casque");
        product.setStockQuantity(100);

        when(cartRepository.findById(1L)).thenReturn(Optional.of(cart));
        when(productRepository.findById(2L)).thenReturn(Optional.of(product));
        when(cartRepository.save(any())).thenReturn(cart);

        Cart result = cartService.addProduct(1L, 2L, 2);
        assertEquals(1, result.getItems().size());
        assertEquals("Casque", result.getItems().get(0).getProduct().getName());
    }
}
