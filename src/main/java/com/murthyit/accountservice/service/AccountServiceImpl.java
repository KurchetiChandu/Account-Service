package com.murthyit.accountservice.service;

import com.murthyit.accountservice.dto.AccountRequest;
import com.murthyit.accountservice.dto.AccountResponse;
import com.murthyit.accountservice.entity.Account;
import com.murthyit.accountservice.exceptions.AccountNotFoundException;
import com.murthyit.accountservice.exceptions.InsufficientBalanceException;
import com.murthyit.accountservice.repository.AccountRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements  AccountService{

    private final AccountRepository accountRepository;

    @Override
    @Transactional
    public AccountResponse createAccount(AccountRequest req) {
      Account  account=Account.builder()
                .accountNumber(generateAccountNumber())
                .userId(req.getUserId())
                .balance(req.getInitialBalance())
                .accountType(req.getAccountType())
                .status("ACTIVE")
                .build();
      Account savedAccount=accountRepository.save(account);

        return mapToResponce(savedAccount);
    }

    @Override
    //@Transactional(readOnly = true)
    public AccountResponse getAccountById(Long id) {
        Account account=getAccount(id);
        return mapToResponce(account);
    }

    @Override
    //@Transactional(readOnly = true)
    public List<AccountResponse> getAccountsByUserId(Long userId) {
        return accountRepository.findByUserId(userId) .stream() .map(this::mapToResponce) .toList();
    }

    @Override
    @Transactional
    public AccountResponse deposit(Long accountId, BigDecimal amount) {
        validateAmount(amount);
        Account account = getAccount(accountId);
        account.setBalance( account.getBalance().add(amount) );
        Account updatedAccount = accountRepository.save(account);
        return mapToResponce(updatedAccount);
    }

    @Override
    public AccountResponse withdraw(Long accountId, BigDecimal amount) {
        validateAmount(amount);
        Account account = getAccount(accountId);
        if (account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException( "Insufficient balance for account: " + account.getAccountNumber() );
        }
        account.setBalance( account.getBalance().subtract(amount) );
        Account updatedAccount = accountRepository.save(account);
        return mapToResponce(updatedAccount);
    }

    @Override
    //@Transactional(readOnly = true)
    public AccountResponse getBalance(Long accountId) {
        Account account = getAccount(accountId);
        return mapToResponce(account);
    }

    private Account getAccount(Long accountId) {
        return accountRepository.findById(accountId) .orElseThrow(() -> new AccountNotFoundException( "Account not found with id: " + accountId ));
    }

    private void validateAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) { throw new IllegalArgumentException( "Amount must be greater than zero" ); }
    }

    private String generateAccountNumber() {
        return "ACC" + UUID.randomUUID() .toString() .replace("-", "") .substring(0, 12) .toUpperCase();
    }

    private AccountResponse mapToResponce(Account savedAccount) {
        return AccountResponse.builder()
                .id(savedAccount.getId())
                .accountNumber(savedAccount.getAccountNumber())
                .userId(savedAccount.getUserId())
                .balance(savedAccount.getBalance())
                .accountType(savedAccount.getAccountType())
                .status(savedAccount.getStatus())
                .build();
    }

}
