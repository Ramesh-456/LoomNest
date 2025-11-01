package com.loom.nest.product.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.loom.nest.product.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, UUID>{

}
