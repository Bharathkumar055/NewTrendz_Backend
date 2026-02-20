package com.trendz.demo.dto;

public class ReviewRequestDTO {
	
	private String reviewContent;
    private Integer rating;
    private int productId;
    
    public ReviewRequestDTO() {
		// TODO Auto-generated constructor stub
	}

	public ReviewRequestDTO(String reviewContent, Integer rating, int productId) {
		super();
		this.reviewContent = reviewContent;
		this.rating = rating;
		this.productId = productId;
	}

	public String getReviewContent() {
		return reviewContent;
	}

	public void setReviewContent(String reviewContent) {
		this.reviewContent = reviewContent;
	}

	public Integer getRating() {
		return rating;
	}

	public void setRating(Integer rating) {
		this.rating = rating;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}
	
	
    

}
