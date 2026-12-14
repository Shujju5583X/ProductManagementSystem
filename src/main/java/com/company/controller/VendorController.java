package com.company.controller;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.company.dto.ProductRequest;
import com.company.dto.ProductResponse;
import com.company.entity.Products;
import com.company.entity.Users;
import com.company.service.ProductsService;
import com.company.service.UsersService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/vendor/products")
public class VendorController {
	@Autowired
	ProductsService service;

	@Autowired
	UsersService uservice;

	@GetMapping
	public List<ProductResponse> getProducts(Principal principal) {
		Users us = uservice.getUsersByName(principal.getName());
		List<ProductResponse> response = new ArrayList<>();
		for (Products product : service.getProductsByUser(us)) {
			response.add(new ProductResponse(product));
		}
		return response;
	}

	@PostMapping
	public ProductResponse addProduct(@Valid @RequestBody ProductRequest request, Principal principal) {
		Users us = uservice.getUsersByName(principal.getName());
		Products p = new Products(request.getName(), request.getDescription(), request.getPrice(), request.getQuantity());
		p.setUser(us);
		return new ProductResponse(service.addProducts(p));
	}

	@PutMapping("/{id}")
	public ProductResponse updateProduct(@PathVariable int id, @Valid @RequestBody ProductRequest request,
			Principal principal) {
		ownedProduct(id, principal);
		Products ps = new Products(request.getName(), request.getDescription(), request.getPrice(), request.getQuantity());
		return new ProductResponse(service.updateProducts(id, ps));
	}

	@DeleteMapping("/{id}")
	public String deleteProduct(@PathVariable int id, Principal principal) {
		ownedProduct(id, principal);
		service.deleteProducts(id);
		return "Deleted";
	}

	private Products ownedProduct(int id, Principal principal) {
		Products product = service.getProductsById(id);
		if (product == null) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found");
		}
		if (!product.getUser().getUsername().equals(principal.getName())) {
			throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You can only modify your own products");
		}
		return product;
	}
}
