package com.trendz.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery.FetchableFluentQuery;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.trendz.demo.dto.ProductRequestDTO;
import com.trendz.demo.dto.ProductResponseDTO;
import com.trendz.demo.entity.Product;

import com.trendz.demo.repository.ProductJpaRepository;


@Service
public class ProductJpaService  {
	@Autowired
	private ProductJpaRepository productRepo;
	
	private ProductResponseDTO mapToResponse(Product product) {
		return new ProductResponseDTO(
				product.getProductId(), 
				product.getProductName(),
				product.getPrice());
	}
	
	private Product mapToEntity(ProductRequestDTO dto) {
		Product product = new Product();
		product.setProductName(dto.getProductName());
		product.setPrice(dto.getPrice());
		return product;
		
	}
	
	public List<ProductResponseDTO> getAllProducts() {
		
		List<Product> p = productRepo.findAll();
		List<ProductResponseDTO> list = new ArrayList<>();
		
		for(Product products:p) list.add(mapToResponse(products));
		return list;
	}

	
	public ProductResponseDTO getProductByid(int productId) {
		
		 Product p = productRepo.findById(productId)
				.orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found with id " + productId));
		 
		 return mapToResponse(p);
	}

	
	public ProductResponseDTO addProduct(ProductRequestDTO dto) {
		Product p = mapToEntity(dto);
		Product save = productRepo.save(p) ;
		return mapToResponse(save);
		 
	}

	
	public  ProductResponseDTO updateProduct(int productId, ProductRequestDTO dto) {
		Product p = productRepo.findById(productId)
				.orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found with id " + productId));
			p.setProductName(dto.getProductName());
			p.setPrice(dto.getPrice());
			return mapToResponse(productRepo.save(p)) ;
}     
	
	public void deleteProduct(int productId) {
		
		if(!productRepo.existsById(productId)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found with id " + productId);
		
		
		productRepo.deleteById(productId);
		throw new ResponseStatusException(HttpStatus.NO_CONTENT);
		
	}
}
