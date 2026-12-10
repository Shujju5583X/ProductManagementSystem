package com.company.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.company.entity.Products;

public interface ProductsRepository extends JpaRepository<Products, Integer> {
	
}
