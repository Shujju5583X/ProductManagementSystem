package com.company.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.company.entity.Products;
import com.company.entity.Users;
import com.company.repository.ProductsRepository;

@Service
public class ProductsService {
	@Autowired
	ProductsRepository repo;
	

	public Products addProducts(Products p) {
		return repo.save(p);
	}

	public List<Products> getProduts() {
		return repo.findAll();
	}

	public Products getProductsById(int id) {
		return repo.findById(id).orElse(null);
	}

	public List<Products> getProductsByUser(Users user) {
		return repo.findByUser(user);
	}

	public void deleteProducts(int id) {
		repo.deleteById(id);
	}

	public Products updateProducts(int id,Products updateProducts) {
		Products ps = repo.findById(id).orElse(null);
		ps.setName(updateProducts.getName());
		ps.setDescription(updateProducts.getDescription());
		ps.setPrice(updateProducts.getPrice());
		ps.setQuantity(updateProducts.getQuantity());
		return repo.save(ps);
	}

}