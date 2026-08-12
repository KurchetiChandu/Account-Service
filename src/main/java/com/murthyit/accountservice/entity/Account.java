package com.murthyit.accountservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "accounts")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long   id;
    @Column(nullable = false,unique = true)
    private String  accountNumber;
    @Column(nullable = false)
    private Long userId;
    @Column(nullable = false,precision = 19,scale = 4)
    private BigDecimal balance;
    @Column(nullable = false)
    private String accountType;
    @Column(nullable = false)
    private String status;
}
