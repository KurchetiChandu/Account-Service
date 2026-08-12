package com.murthyit.accountservice.controller;

import com.murthyit.accountservice.dto.AccountRequest;
import com.murthyit.accountservice.dto.AccountResponse;
import com.murthyit.accountservice.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<AccountResponse> createAccount(@Valid @RequestBody AccountRequest   request) {
        return ResponseEntity .status(HttpStatus.CREATED) .body(accountService.createAccount(request));
    }


    @GetMapping("/{id}")
    public ResponseEntity<AccountResponse> getAccount(@PathVariable Long id) {
        return ResponseEntity.ok( accountService.getAccountById(id) );
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<AccountResponse>> getAccountsByUser(@PathVariable Long userId) {
        return ResponseEntity.ok( accountService.getAccountsByUserId(userId) );
    }

    @PostMapping("/{id}/deposit")
    public ResponseEntity<AccountResponse> deposit( @PathVariable Long id, @RequestParam BigDecimal amount) {
        return ResponseEntity.ok( accountService.deposit(id, amount) );
    }

    @PostMapping("/{id}/withdraw")
    public ResponseEntity<AccountResponse> withdraw( @PathVariable Long id, @RequestParam BigDecimal amount) {
        return ResponseEntity.ok( accountService.withdraw(id, amount) );
    }

    @GetMapping("/{id}/balance")
    public ResponseEntity<AccountResponse> getBalance( @PathVariable Long id) {
        return ResponseEntity.ok( accountService.getBalance(id) );
    }

}
