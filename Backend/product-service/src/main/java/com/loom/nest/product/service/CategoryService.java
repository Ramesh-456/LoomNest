package com.loom.nest.product.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.loom.nest.product.dto.CategoryCreateRequestDTO;
import com.loom.nest.product.dto.CategoryUpdateRequestDTO;
import com.loom.nest.product.entity.Category;

public interface CategoryService {
    List<Category> findAll();
    Category save(CategoryCreateRequestDTO categoryCreateRequestDTO);
    Optional<Category> findById(UUID id);
    void delete(UUID id);
    Optional<Category> update(UUID id, CategoryUpdateRequestDTO categoryUpdateRequestDTO);
}
