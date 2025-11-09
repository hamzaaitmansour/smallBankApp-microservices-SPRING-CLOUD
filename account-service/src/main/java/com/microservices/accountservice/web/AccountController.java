package com.microservices.accountservice.web;

import com.microservices.accountservice.clients.CustomerRestClient;
import com.microservices.accountservice.entities.BankAccount;
import com.microservices.accountservice.model.Customer;
import com.microservices.accountservice.repo.BankAccountRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {
    @Autowired
    private BankAccountRepo bankAccountRepo;
    @Autowired
    private CustomerRestClient customerRestClient;


    @GetMapping()
    public List<BankAccount> getAllAccounts(){
        List<BankAccount>  accs=  bankAccountRepo.findAll();
        accs.forEach(acc->acc.setCustomer(customerRestClient.findById(acc.getCustomerId())));

        return accs;
    }

    @GetMapping("/{id}")
    public BankAccount getAccountById(@PathVariable String id){
        System.out.println("id = " + id);
        BankAccount ba= bankAccountRepo.findById(id).orElseThrow(()->new RuntimeException("Account not found"));
        Customer customer = customerRestClient.findById(ba.getCustomerId());
        System.out.println("customer = " + customer.toString());
        ba.setCustomer(customer);
        return ba;
    }


}
