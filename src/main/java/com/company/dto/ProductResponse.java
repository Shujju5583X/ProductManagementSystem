package com.company.dto;

import com.company.entity.Products;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
public class ProductResponse {

	private int id;
	private String name;
	private String description;
	private double price;
	private int quantity;
	private String vendorName;

	public ProductResponse(Products product) {
		this.id = product.getId();
		this.name = product.getName();
		this.description = product.getDescription();
		this.price = product.getPrice();
		this.quantity = product.getQuantity();
		this.vendorName = product.getUser() != null ? product.getUser().getUsername() : null;
	}
}
