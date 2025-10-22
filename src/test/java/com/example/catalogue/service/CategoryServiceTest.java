package com.example.catalogue.service;

import com.example.catalogue.model.Category;
import com.example.catalogue.repository.CategoryRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CategoryServiceTest {

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private CategoryService categoryService;

    @Test
    void testAddCategory() {
        Category cat = new Category();
        cat.setName("Informatique");

        when(categoryRepository.save(any())).thenReturn(cat);

        Category result = categoryService.addCategory(cat);
        assertEquals("Informatique", result.getName());
        verify(categoryRepository).save(cat);
    }

    @Test
    void testUpdateCategory() {
        Category existing = new Category();
        existing.setId(1L);
        existing.setName("Accessoires");

        Category updated = new Category();
        updated.setName("Accessoires PC");

        when(categoryRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(categoryRepository.save(any())).thenReturn(updated);

        Category result = categoryService.updateCategory(1L, updated);
        assertEquals("Accessoires PC", result.getName());
    }
}
