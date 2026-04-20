package com.tmdt.m4s2b4.repository;

import com.tmdt.m4s2b4.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
