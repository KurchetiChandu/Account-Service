package com.murthyit.accountservice.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AccountResponse {
    private Long id;
    private String accountNumber;
    private Long userId;
    private BigDecimal balance;
    private String accountType;
    private String status;
}
