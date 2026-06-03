package com.bai1.controller;

import com.bai1.dto.AccountRequest;
import com.bai1.entity.UserAccount;
import com.bai1.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<UserAccount> create(
            @RequestBody AccountRequest request
    ){
        return ResponseEntity.ok(
                accountService.create(request)
        );
    }
}
