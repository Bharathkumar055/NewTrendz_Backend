package com.trendz.demo.dto;

public class ProductRequestDTO {
	private String productName;
	private Double price;
	
	public ProductRequestDTO() {
		
	}

	public ProductRequestDTO(String productName, Double price) {
		super();
		this.productName = productName;
		this.price = price;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}
	

}
