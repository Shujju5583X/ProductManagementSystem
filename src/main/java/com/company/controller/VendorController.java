package com.company.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.company.entity.Products;
import com.company.entity.Users;
import com.company.service.ProductsService;
import com.company.service.UsersService;

@RestController
@RequestMapping("/vendor")
public class VendorController {
	@Autowired
	ProductsService service;
	
	@Autowired
	UsersService uservice;

	@PostMapping("/addProducts")
	public Products addProducts(@RequestParam String name, @RequestParam String description, @RequestParam double price,
			@RequestParam int quantity, Principal obj) {
		Users us = uservice.getUsersByName(obj.getName());
		Products p = new Products(name, description, price, quantity);
		p.setUser(us);
		return service.addProducts(p);
	}

	@DeleteMapping("/deleteProducts/{id}")
	public String deleteProducts(@PathVariable int id) {
		service.deleteProducts(id);
		return "Deleted";
	}

	@PutMapping("/updateProducts/{id}")
	public Products updateProducts(@PathVariable int id,@RequestParam String name, @RequestParam String description, @RequestParam double price,
			@RequestParam int quantity) {
		Products ps = new Products(name,description,price, quantity);
		return service.updateProducts(id, ps);
	}
}
