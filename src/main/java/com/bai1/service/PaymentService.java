package com.bai1.service;

import com.bai1.dto.PaymentRequest;
import com.bai1.entity.Order;
import com.bai1.repository.OrderRepository;
import com.bai1.repository.UserAccountRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final OrderRepository orderRepository;
    private final UserAccountRepository accountRepository;

    @Transactional
    public void pay(PaymentRequest request){

        try {

            if(request.getAmount() == 9999){
                throw new RuntimeException("Đứt kết nối DB");
            }

            Order order = orderRepository.findById(
                    request.getOrderId()
            ).orElse(null);

            if(order == null){

                log.warn(
                        "Không tìm thấy order id={}",
                        request.getOrderId()
                );

                return;
            }

            if(!order.getUser().getId()
                    .equals(request.getUserId())){

                log.warn(
                        "User={} cố thanh toán order={} không thuộc quyền sở hữu",
                        request.getUserId(),
                        order.getId()
                );

                return;
            }

            if("PAID".equals(order.getStatus())){

                log.warn(
                        "Order={} đã được thanh toán trước đó",
                        order.getId()
                );

                return;
            }

            com.bai1.entity.UserAccount account =
                    accountRepository.findByUserId(
                            request.getUserId()
                    ).orElse(null);

            if(account == null){

                log.warn(
                        "Không tìm thấy tài khoản user={}",
                        request.getUserId()
                );

                return;
            }

            if(account.getBalance()
                    < request.getAmount()){

                log.warn(
                        "Số dư không đủ user={} balance={} amount={}",
                        request.getUserId(),
                        account.getBalance(),
                        request.getAmount()
                );

                return;
            }

            account.setBalance(
                    account.getBalance()
                            - request.getAmount()
            );

            order.setStatus("PAID");

            accountRepository.save(account);
            orderRepository.save(order);

            log.info(
                    "Thanh toán thành công order={} user={} amount={}",
                    order.getId(),
                    request.getUserId(),
                    request.getAmount()
            );

        } catch (Exception e){

            log.error(
                    "Lỗi hệ thống khi thanh toán",
                    e
            );

            throw e;
        }
    }
}
