package com.ecart.ecart.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecart.ecart.Entity.Order;
import com.ecart.ecart.dto.CreateOrderRequestDto;
import com.ecart.ecart.dto.OrderCreatedDto;
import com.ecart.ecart.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

	@Autowired
	private OrderService orderService;
	
	@PostMapping
	public ResponseEntity<?> createOrder(@RequestBody CreateOrderRequestDto createOrderRequestDto) {
		OrderCreatedDto orderCreated = orderService.createOrder(createOrderRequestDto);
		return ResponseEntity.ok().body(orderCreated);
	}
	
	@GetMapping("/{referenceId}")
	public ResponseEntity<?> getOrderByRefId(@PathVariable String referenceId) {
		Order order = orderService.getOrderByRefId(referenceId);
		return ResponseEntity.ok().body(order);
	}
}
