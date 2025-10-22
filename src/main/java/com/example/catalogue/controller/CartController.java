package com.example.catalogue.controller;

import com.example.catalogue.model.Cart;
import com.example.catalogue.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/carts")
public class CartController {

    @Autowired private CartService service;

    @PostMapping
    public Cart createCart() {
        return service.createCart();
    }

    @PostMapping("/{cartId}/add")
    public Cart addProduct(@PathVariable Long cartId,
                           @RequestParam Long productId,
                           @RequestParam int quantity) {
        return service.addProduct(cartId, productId, quantity);
    }

    @PutMapping("/{cartId}/item/{itemId}")
    public Cart updateItem(@PathVariable Long cartId,
                           @PathVariable Long itemId,
                           @RequestParam int quantity) {
        return service.updateItem(cartId, itemId, quantity);
    }

    @DeleteMapping("/{cartId}/item/{itemId}")
    public Cart removeItem(@PathVariable Long cartId,
                           @PathVariable Long itemId) {
        return service.removeItem(cartId, itemId);
    }

    @GetMapping("/{cartId}/total")
    public double getTotal(@PathVariable Long cartId) {
        return service.getTotal(cartId);
    }
}
