package com.tvz.app.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class ProductDto {
	
	@NotBlank(message="name must be require")
	@Size(min=3, max=30, message="Name must be 3 to 20 characters long")
	private String prod_name;
	
	@NotNull(message="price must require")
	@Positive(message="price should be positive")
	@Min(value=1000, message="price should be greater than 1000")
	@Max(value=50000, message="price should be lesser than 50000")
	private double price;

	public String getProd_name() {
		return prod_name;
	}

	public void setProd_name(String prod_name) {
		this.prod_name = prod_name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}
}