package com.tmdt.m4s2b4.service;

import com.tmdt.m4s2b4.dto.OrderResponse;
import com.tmdt.m4s2b4.entity.Order;
import com.tmdt.m4s2b4.exception.ResourceNotFoundException;
import com.tmdt.m4s2b4.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public Order getOrderById(Long id) {

        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", id));
    }
}
