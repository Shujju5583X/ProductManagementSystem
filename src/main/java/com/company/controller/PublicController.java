package com.company.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.company.dto.ProductResponse;
import com.company.entity.Products;
import com.company.service.ProductsService;

@RestController
@RequestMapping("/api")
public class PublicController {
	@Autowired
	ProductsService pservice;

	@GetMapping("/products")
	public List<ProductResponse> getProducts() {
		List<ProductResponse> response = new ArrayList<>();
		for (Products product : pservice.getProduts()) {
			response.add(new ProductResponse(product));
		}
		return response;
	}

	@GetMapping("/products/{id}")
	public ProductResponse getProductsById(@PathVariable int id) {
		Products product = pservice.getProductsById(id);
		if (product == null) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found");
		}
		return new ProductResponse(product);
	}
}
