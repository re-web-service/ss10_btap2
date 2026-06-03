package com.bai1.controller;

import com.bai1.dto.PaymentRequest;
import com.bai1.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/pay")
    public ResponseEntity<String> pay(
            @RequestBody PaymentRequest request
    ){

        paymentService.pay(request);

        return ResponseEntity.ok(
                "Thanh toán thành công"
        );
    }
}
