package com.murthyit.accountservice.service;

import com.murthyit.accountservice.dto.AccountRequest;
import com.murthyit.accountservice.dto.AccountResponse;

import java.math.BigDecimal;
import java.util.List;

public interface AccountService {
    AccountResponse createAccount(AccountRequest req);
    AccountResponse  getAccountById(Long id);
    List<AccountResponse> getAccountsByUserId(Long userId);
    AccountResponse deposit(Long accountId, BigDecimal amount);
    AccountResponse withdraw(Long accountId, BigDecimal amount);
    AccountResponse getBalance(Long accountId);
    //updateAccount();
    //deleteAccount();
}
