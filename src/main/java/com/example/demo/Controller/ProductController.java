package com.example.demo.Controller;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.Productdetails;
import com.example.demo.Repository.ProductRepository;

@RestController
@RequestMapping("/purchase")
public class ProductController {

	private final ProductRepository repository;

	public ProductController(ProductRepository repository) {
		super();
		this.repository = repository;
	}
     
	@PostMapping
	
	public void storeProuct(@RequestBody Productdetails product) {
		
		repository.storeProduct(product);
		
	}
	
	@GetMapping 
	
	public List<Productdetails> findProduct(){
		
		return repository.findAllPurchase();
	}
}
