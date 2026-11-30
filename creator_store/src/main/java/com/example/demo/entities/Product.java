package com.example.demo.entities;

import java.math.BigDecimal;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Column(nullable = false)
	private String name;
	private String description;
	private String category;
	
	@Column(nullable = false)
	private BigDecimal price;
	
	@Column(name = "stock_quantity" ,nullable = false)
	private Integer stockquantity;
	
	@JsonIgnore
	@OneToMany
	private List<OrderItem> orderItem;
}