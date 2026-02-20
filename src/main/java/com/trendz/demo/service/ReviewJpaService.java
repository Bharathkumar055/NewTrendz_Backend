package com.trendz.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.trendz.demo.dto.ProductResponseDTO;
import com.trendz.demo.dto.ReviewRequestDTO;
import com.trendz.demo.dto.ReviewResponseDTO;
import com.trendz.demo.entity.Product;
import com.trendz.demo.entity.Review;
import com.trendz.demo.repository.ProductJpaRepository;
import com.trendz.demo.repository.ReviewJpaRepository;


@Service
public class ReviewJpaService  {
	@Autowired
	private ReviewJpaRepository reviewRepo;
	@Autowired
	private ProductJpaRepository productRepo;
	private ProductResponseDTO mapProduct(Product p) {
		return new ProductResponseDTO(
                p.getProductId(),
                p.getProductName(),
                p.getPrice());
	}
	private ReviewResponseDTO mapToResponse(Review review) {
		return new ReviewResponseDTO(
				review.getReviewId(),
				review.getReviewContent(),
				review.getRating(),
				review.getProduct().getProductId());
 	}
	
//	private void mapToEntity(ReviewResponseDTO dto) {
//		Product product = productRepo.findById(dto.getProductId())
//                .orElseThrow(() ->
//                        new ResponseStatusException(HttpStatus.NOT_FOUND));
//		Review review = new Review();
//		review.setReviewContent(dto.getReviewContent());
//		review.setRating(dto.getRating());
//		review.setProduct(product);
//	}
	
	public List<ReviewResponseDTO> getAllReviews() {
		List<ReviewResponseDTO> list=new ArrayList<>();
		for(Review review:reviewRepo.findAll()) list.add(mapToResponse(review));
		return list;    
	}

	
	public ReviewResponseDTO getReviewById(int reviewId) {
		Review r=reviewRepo.findById(reviewId)
				.orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Review not found with id "+reviewId));
		return mapToResponse(r);
	}

	
	public ReviewResponseDTO addReview(ReviewRequestDTO dto) {
		
		
		Product product =productRepo.findById(dto.getProductId())
		            .orElseThrow(()->new RuntimeException("product not found"));
		
		Review review = new Review();

        review.setReviewContent(dto.getReviewContent());
        review.setRating(dto.getRating());
        review.setProduct(product);

        reviewRepo.save(review);

        return mapToResponse(review);
	}

	
	public Review updateReview(int reviewId, Review review) {
		Optional<Review> or = reviewRepo.findById(reviewId);
		if(!or.isPresent())throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Review not found with id " + reviewId);
		Review r = or.get();
			r.setReviewContent(review.getReviewContent());
			r.setRating(review.getRating());
			
			int productId = review.getProduct().getProductId();
			Product product=productRepo.findById(productId).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found with id " + productId));
			r.setProduct(product);
			return reviewRepo.save(r);
		
	}

	
	public void deleteReview(int reviewId) {
		if(!reviewRepo.existsById(reviewId))throw new ResponseStatusException(HttpStatus.NOT_FOUND,"review not found with id "+reviewId);
		reviewRepo.deleteById(reviewId);
		throw new ResponseStatusException(HttpStatus.NO_CONTENT);
		
	}
	
	 public Product getProductOfReview(int reviewId) {
		 Review r = reviewRepo.findById(reviewId).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"review not found with id "+reviewId));
		 return r.getProduct();
	 }

}
