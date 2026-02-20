package com.trendz.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.trendz.demo.dto.ProductRequestDTO;
import com.trendz.demo.dto.ProductResponseDTO;
import com.trendz.demo.dto.ReviewRequestDTO;
import com.trendz.demo.dto.ReviewResponseDTO;
import com.trendz.demo.entity.Product;
import com.trendz.demo.entity.Review;
import com.trendz.demo.service.ProductJpaService;
import com.trendz.demo.service.ReviewJpaService;

@RestController
@RequestMapping("/products")
public class ProductController {
	@Autowired
	private ProductJpaService service;
	@Autowired
	private ReviewJpaService reviewService;
	
	@GetMapping//api1
	public List<ProductResponseDTO> getAllProducts() {
		return service.getAllProducts();
	}
	@PostMapping//api2
	public ProductResponseDTO addProduct(@RequestBody ProductRequestDTO dto) {
		return service.addProduct(dto);
	}
	@GetMapping("/{productId}")//api3
	public ProductResponseDTO getProductById(@PathVariable int productId) {
		return service.getProductByid(productId);
	}
	@PutMapping("/{productId}")//api4
	public ProductResponseDTO updateProduct(@PathVariable int productId,@RequestBody ProductRequestDTO dto) {
		return service.updateProduct(productId, dto);
	}
	@DeleteMapping("/{productId}")//api5
	public void deleteProduct(@PathVariable int productId) {
		service.deleteProduct(productId);
		
	}
	@GetMapping("/reviews")//api 6
	public List<ReviewResponseDTO> getAllReviews(){
		return reviewService.getAllReviews();
	}
	@PostMapping("/reviews")//api 7
	public ReviewResponseDTO addReview(@RequestBody ReviewRequestDTO dto) {
		return reviewService.addReview(dto);
	}
	@GetMapping("/reviews/{reviewId}")//api 8
	public ReviewResponseDTO getReviewById(@PathVariable int reviewId) {
		return reviewService.getReviewById(reviewId);
	}
	@PutMapping("/reviews/{reviewId}")//api 9
	public Review updateReview(@PathVariable int reviewId,@RequestBody Review review) {
		return reviewService.updateReview(reviewId, review);
	}
	@DeleteMapping("/reviews/{reviewId}")//api 10
	public void deleteReview(@PathVariable int reviewId) {
		
		reviewService.deleteReview(reviewId);
	}
	

}
