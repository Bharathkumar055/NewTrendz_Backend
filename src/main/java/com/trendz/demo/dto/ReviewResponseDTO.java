package com.trendz.demo.dto;

public class ReviewResponseDTO {
	
	private int reviewId;
    private String reviewContent;
    private Integer rating;
    private int productId;
    
    public ReviewResponseDTO() {
		// TODO Auto-generated constructor stub
	}

	public ReviewResponseDTO(int reviewId, String reviewContent, Integer rating, int productId) {
		super();
		this.reviewId = reviewId;
		this.reviewContent = reviewContent;
		this.rating = rating;
		this.productId = productId;
	}

	public int getReviewId() {
		return reviewId;
	}

	public String getReviewContent() {
		return reviewContent;
	}

	public Integer getRating() {
		return rating;
	}

	public int getProductId() {
		return productId;
	}
	
    
    

}
