package com.company.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.company.dto.ProductResponse;
import com.company.dto.UserRequest;
import com.company.dto.UserResponse;
import com.company.entity.Products;
import com.company.entity.Users;
import com.company.service.ProductsService;
import com.company.service.UsersService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/admin")
@Validated
public class AdminController {
	@Autowired
	UsersService service;

	@Autowired
	ProductsService pservice;

	@PostMapping("/vendors")
	public UserResponse addVendor(@Valid @RequestBody UserRequest request) {
		Users us = new Users(request.getUsername(), request.getPassword(), request.getEmail(), "VENDOR");
		return new UserResponse(service.addUsers(us));
	}

	@GetMapping("/vendors")
	public List<UserResponse> getVendors() {
		List<UserResponse> response = new ArrayList<>();
		for (Users us : service.getUsers()) {
			if ("VENDOR".equalsIgnoreCase(us.getRole())) {
				response.add(new UserResponse(us));
			}
		}
		return response;
	}

	@PutMapping("/vendors/{id}")
	public UserResponse updateVendor(@PathVariable int id, @Valid @RequestBody UserRequest request) {
		Users updateVendor = new Users(request.getUsername(), request.getPassword(), request.getEmail(), "VENDOR");
		return new UserResponse(service.updateUser(id, updateVendor));
	}

	@DeleteMapping("/vendors/{id}")
	public String deleteVendor(@PathVariable int id) {
		service.deleteUsers(id);
		return "Deleted";
	}

	@GetMapping("/products")
	public List<ProductResponse> getProducts() {
		List<ProductResponse> response = new ArrayList<>();
		for (Products product : pservice.getProduts()) {
			response.add(new ProductResponse(product));
		}
		return response;
	}
}
