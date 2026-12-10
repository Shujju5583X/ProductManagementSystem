package com.company.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.company.entity.Products;
import com.company.service.ProductsService;
import com.company.service.UsersService;

@RestController
@RequestMapping("/api")
public class PublicController {
	@Autowired
	ProductsService pservice;
	
	@Autowired
	UsersService uservice;
	
	@GetMapping("/getProducts")
	public List<Products> getProducts() {
		return pservice.getProduts();
	}
	
	@GetMapping("/getProductById/{id}")
	public Products getProductsById(@PathVariable int id) {
		return pservice.getProductsById(id);
	}
}

