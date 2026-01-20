package com.ecart.ecart.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecart.ecart.dto.ProductReviewDto;
import com.ecart.ecart.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products/reviews")
public class ProducReviewController {
	
	@Autowired
	private ProductService productService;

	@PostMapping
	public ResponseEntity<?> addReview(@RequestBody @Valid ProductReviewDto reviewDto ) {
		productService.addReview(reviewDto);
		return ResponseEntity.status(HttpStatus.CREATED).body("Review added successfully");
	}
}
