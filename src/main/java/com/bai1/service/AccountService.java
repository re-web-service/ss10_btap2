package com.bai1.service;

import com.bai1.dto.AccountRequest;
import com.bai1.entity.User;
import com.bai1.entity.UserAccount;
import com.bai1.repository.UserAccountRepository;
import com.bai1.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountService {

    private final UserRepository userRepository;
    private final UserAccountRepository accountRepository;

    public UserAccount create(AccountRequest request){

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(
                        () -> new RuntimeException("User not found")
                );

        UserAccount account = UserAccount.builder()
                .user(user)
                .balance(request.getBalance())
                .build();

        log.info(
                "Tạo tài khoản thành công cho user={}",
                user.getId()
        );

        return accountRepository.save(account);
    }
}