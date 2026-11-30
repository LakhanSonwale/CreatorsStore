package com.example.demo.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class OrderRequest {
	
	private String customerName;
	private String customerEmail;
	private List<OrderItemRequest> items;
	
}
