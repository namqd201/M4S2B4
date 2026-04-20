package com.tmdt.m4s2b4.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
public class OrderResponse {
    private String orderNumber;
    private String customerName;
    private LocalDateTime orderDate;
}
