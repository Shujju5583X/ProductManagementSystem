package com.company.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.company.entity.Products;
import com.company.entity.Users;

public interface ProductsRepository extends JpaRepository<Products, Integer> {
	List<Products> findByUser(Users user);
}
