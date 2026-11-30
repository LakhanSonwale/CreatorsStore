package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.ProductRepo;
import com.example.demo.entities.Product;

@Service
public class ProductService {

	@Autowired
	ProductRepo productRepo;

	public Product createProduct(Product product) {
		return productRepo.save(product);
	}

	public List<Product> getAllProducts() {
		
		return productRepo.findAll();
	}

	public Product updateProduct(Long id, Product product) {
		Product existingProduct = productRepo.findById(id)
		        .orElseThrow(() -> new RuntimeException("Product not found"));
		
		existingProduct.setCategory(product.getCategory());
		existingProduct.setPrice(product.getPrice());
		existingProduct.setStockquantity(product.getStockquantity());
		
		return productRepo.save(existingProduct);
	}

	public String deleteProduct(Long id) {
		productRepo.deleteById(id);
		return "Product Deleted Successfully";
	}
}
