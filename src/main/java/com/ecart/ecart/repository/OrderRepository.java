package com.ecart.ecart.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecart.ecart.Entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
     Optional<Order> findByReferenceId(String referenceId);
}
