package com.example.catalogue.service;

import com.example.catalogue.model.*;
import com.example.catalogue.repository.CartRepository;
import com.example.catalogue.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CartService {

    @Autowired private CartRepository cartRepo;
    @Autowired private ProductRepository productRepo;

    public Cart createCart() {
        return cartRepo.save(new Cart());
    }

    public Cart addProduct(Long cartId, Long productId, int quantity) {
        Cart cart = cartRepo.findById(cartId).orElseThrow();
        Product product = productRepo.findById(productId).orElseThrow();

        CartItem item = new CartItem();
        item.setProduct(product);
        item.setQuantity(quantity);

        cart.getItems().add(item);
        return cartRepo.save(cart);
    }

    public Cart updateItem(Long cartId, Long itemId, int newQuantity) {
        Cart cart = cartRepo.findById(cartId).orElseThrow();
        cart.getItems().stream()
            .filter(i -> i.getId().equals(itemId))
            .findFirst()
            .ifPresent(i -> i.setQuantity(newQuantity));
        return cartRepo.save(cart);
    }

    public Cart removeItem(Long cartId, Long itemId) {
        Cart cart = cartRepo.findById(cartId).orElseThrow();
        cart.getItems().removeIf(i -> i.getId().equals(itemId));
        return cartRepo.save(cart);
    }

    public double getTotal(Long cartId) {
        Cart cart = cartRepo.findById(cartId).orElseThrow();
        return cart.getTotalAmount();
    }
}
