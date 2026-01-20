package com.ecart.ecart.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecart.ecart.Entity.Order;
import com.ecart.ecart.Entity.OrderItem;
import com.ecart.ecart.Entity.Product;
import com.ecart.ecart.dto.CreateOrderRequestDto;
import com.ecart.ecart.dto.OrderCreatedDto;
import com.ecart.ecart.dto.OrderItemDto;
import com.ecart.ecart.repository.OrderRepository;
import com.ecart.ecart.repository.ProductRepository;

@Service
public class OrderService {
	
	@Autowired
	private ProductRepository productRepository;
	@Autowired
	private OrderRepository orderRepository;
	
	public OrderCreatedDto createOrder(CreateOrderRequestDto createOrderRequestDto){
		Order order = new Order();
		order.setStatus("Pending");
		double totalItemsAmount = 0;
		
		for (OrderItemDto item : createOrderRequestDto.getOrderItems()) {
			OrderItem orderItem = new OrderItem();
			orderItem.setName(item.getName());
			orderItem.setPrice(item.getPrice());
			orderItem.setQuantity(item.getQuantity());
			orderItem.setImage(item.getImage());
			
			Product product = productRepository.findById(item.getProductId()).orElseThrow(() -> new RuntimeException("Product not found"));
			orderItem.setProduct(product);
			totalItemsAmount += item.getPrice() * item.getQuantity();
			
			order.getOrderItems().add(orderItem);
		}
		order.setTotalItemsAmount(totalItemsAmount);
		double totalAmount = 0;
		double taxAmount = 10;
		totalAmount = totalItemsAmount + taxAmount;
		
		order.setTotalAmount(totalAmount);
		order.setTaxAmount(taxAmount);
		String refId = UUID.randomUUID().toString();
		order.setReferenceId(refId);
		orderRepository.save(order);
		return new OrderCreatedDto(refId);
	}
	
	public Order getOrderByRefId(String referenceId) {
		return orderRepository.findByReferenceId(referenceId)
				.orElseThrow(() -> new RuntimeException("Order not found with referenceId: " + referenceId));
	}
}



