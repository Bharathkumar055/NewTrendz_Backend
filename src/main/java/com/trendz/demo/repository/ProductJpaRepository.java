package com.trendz.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.trendz.demo.entity.Product;
@Repository
public interface ProductJpaRepository extends JpaRepository<Product, Integer>{

}
