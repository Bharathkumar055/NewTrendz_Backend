package com.trendz.demo.dto;

public class ProductResponseDTO {
	
	private int productId;
	private String productName;
	private Double price;
	
	public ProductResponseDTO() {
		// TODO Auto-generated constructor stub
	}

	public ProductResponseDTO(int productId, String productName, Double price) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.price = price;
	}

	public int getProductId() {
		return productId;
	}

	public String getProductName() {
		return productName;
	}

	public Double getPrice() {
		return price;
	}
	
	
	

}
