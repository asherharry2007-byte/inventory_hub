
package com.ecommerce.Ecommerce.product.service;

import com.ecommerce.Ecommerce.product.entity.Category;
import com.ecommerce.Ecommerce.product.repository.CategoryRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Category getCategoryById(Long categoryId) {
        return categoryRepository.findById(categoryId)
                .orElseThrow(() ->
                    new RuntimeException("Category not found"));
    }
}
