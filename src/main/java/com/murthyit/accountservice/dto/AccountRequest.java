package com.murthyit.accountservice.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AccountRequest {
    private String  accountNumber;
    @NotNull(message = "User ID is required")
    @Positive(message = "User ID must be positive")
    private Long userId;
    @NotNull(message = "Initial balance is required")
    @Positive(message = "Initial balance must be greater than zero")
    private BigDecimal initialBalance;
    @NotNull(message = "Account type is required")
    @Size(min = 3, max = 20, message = "Invalid account type")
    private String accountType;
}
