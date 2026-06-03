package com.bai1.service;

import com.bai1.dto.OrderRequest;
import com.bai1.entity.Order;
import com.bai1.entity.User;
import com.bai1.repository.OrderRepository;
import com.bai1.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public Order create(OrderRequest request){

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(
                        () -> new RuntimeException("User not found")
                );

        Order order = Order.builder()
                .user(user)
                .totalAmount(request.getTotalAmount())
                .status("PENDING")
                .build();

        log.info(
                "Tạo order thành công userId={} amount={}",
                user.getId(),
                request.getTotalAmount()
        );

        return orderRepository.save(order);
    }
}
