package com.loom.nest.product.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.loom.nest.product.entity.Product;

public interface ProductRepository extends JpaRepository<Product, UUID>{
}
