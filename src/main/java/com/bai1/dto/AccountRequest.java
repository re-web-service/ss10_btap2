package com.bai1.dto;

import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AccountRequest {

    private Long userId;

    @Min(0)
    private Double balance;
}
