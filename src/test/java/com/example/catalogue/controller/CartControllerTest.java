package com.example.catalogue.controller;

import com.example.catalogue.service.CartService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CartController.class)
public class CartControllerTest {

    @Autowired private MockMvc mockMvc;

    @MockBean private CartService service;

    @Test
    void testCreateCart() throws Exception {
        mockMvc.perform(post("/carts"))
               .andExpect(status().isOk());
    }
}
