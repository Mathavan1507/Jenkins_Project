package com.tvz.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tvz.app.dto.ProductDto;
import com.tvz.app.model.Product;
import com.tvz.app.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/product")
public class ProductController {
	
	@Autowired
	private ProductService productService;
	
	@GetMapping
	public List<Product>  getProducts(){
		return productService.getProduct();
	}
	
	@PostMapping
	public Object addProduct(@Valid @RequestBody ProductDto pd) {
		Product p=new Product();
		p.setPrice(pd.getPrice());
		p.setProd_name(pd.getProd_name());
		return productService.addProduct(p);
	}
	
	@PutMapping
	public String updateProduct(@Valid @RequestBody ProductDto p, @RequestParam int id) {
		Product p1 = new Product();
		p1.setPrice(p.getPrice());
		p1.setProd_name(p.getProd_name());
		return productService.udapteProduct(p1,id);
	}
	
	@DeleteMapping
	public String deleteProduct( @RequestParam int id) {
		
		return productService.deleteProduct(id);
		
	}
}
