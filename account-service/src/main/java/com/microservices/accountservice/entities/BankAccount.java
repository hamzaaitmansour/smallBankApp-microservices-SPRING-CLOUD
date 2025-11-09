package com.microservices.accountservice.entities;

import com.microservices.accountservice.enums.AccountType;
import com.microservices.accountservice.model.Customer;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter @Setter @Builder @AllArgsConstructor @NoArgsConstructor
public class BankAccount {
    @Id
    private String account_id;
    private double balance;
    private LocalDate createdAt;
    @Enumerated(EnumType.STRING)
    private AccountType type;
    @Transient
    private Customer customer;
    private long customerId;

}
