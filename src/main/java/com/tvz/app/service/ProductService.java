package com.tvz.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tvz.app.model.Product;
import com.tvz.app.repository.ProductRepository;

@Service
public class ProductService {


	@Autowired
	private ProductRepository productRepo;
	
	public List<Product> getProduct() {
		return productRepo.findAll();
	}

	public Object addProduct(Product p) {
		return productRepo.save(p);
	}

	public String udapteProduct(Product p, int id) {
		Optional<Product> o = productRepo.findById(id);
		if(o != null) {
			Product prod = o.get();
			prod.setProd_name(p.getProd_name());
			prod.setPrice(p.getPrice());
			productRepo.save(prod);
		}
		
		return "Data updated....";
	}

	public String deleteProduct(int id) {
		Product p = productRepo.findById(id).orElse(null);
		
		if(p == null) {
			return "Id Not Found!!";
		}
		productRepo.delete(p);
		return "Data deleted success....";
	}

	}
