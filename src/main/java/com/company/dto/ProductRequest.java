package com.company.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
public class ProductRequest {

	@NotBlank(message = "Product name is required")
	private String name;

	@NotBlank(message = "Description is required")
	private String description;

	@Positive(message = "Price must be greater than 0")
	private double price;

	@PositiveOrZero(message = "Quantity cannot be negative")
	private int quantity;
}
