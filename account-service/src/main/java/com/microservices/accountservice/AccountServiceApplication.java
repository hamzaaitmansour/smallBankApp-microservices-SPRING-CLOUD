package com.microservices.accountservice;

import com.microservices.accountservice.entities.BankAccount;
import com.microservices.accountservice.enums.AccountType;
import com.microservices.accountservice.model.Customer;
import com.microservices.accountservice.repo.BankAccountRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.UUID;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.microservices.accountservice.clients")
public class AccountServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AccountServiceApplication.class, args);
    }


    @Bean
    CommandLineRunner cmd(BankAccountRepo br)
    {
        return new CommandLineRunner() {
            @Override
            public void run(String... args) throws Exception {
                br.save(BankAccount.builder().
                                customerId(1)
                                .account_id(UUID.randomUUID().toString())
                                .balance(9787)
                                .createdAt(LocalDate.now())
                                .type(AccountType.SAVING)
                        .build());


                br.save(BankAccount.builder().
                        customerId(2)
                        .account_id(UUID.randomUUID().toString())
                        .balance(9000)
                        .createdAt(LocalDate.now())
                        .type(AccountType.CURRENT)
                        .build());
            }
        };
    }
}
