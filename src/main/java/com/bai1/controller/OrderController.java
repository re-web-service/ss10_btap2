package com.bai1.controller;

import com.bai1.dto.OrderRequest;
import com.bai1.entity.Order;
import com.bai1.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<Order> create(
            @RequestBody OrderRequest request
    ){
        return ResponseEntity.ok(
                orderService.create(request)
        );
    }
}
