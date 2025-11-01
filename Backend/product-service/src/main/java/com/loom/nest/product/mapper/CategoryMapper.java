package com.loom.nest.product.mapper;

import org.mapstruct.Mapper;

import com.loom.nest.product.dto.CategoryCreateRequestDTO;
import com.loom.nest.product.dto.CategoryResponseDTO;
import com.loom.nest.product.dto.CategoryUpdateRequestDTO;
import com.loom.nest.product.entity.Category;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    Category toEntity(CategoryCreateRequestDTO categoryCreateRequestDTO);
    Category toEntity(CategoryUpdateRequestDTO CategoryUpdateRequestDTO);
    CategoryResponseDTO toResponseDTO(Category category);
}
