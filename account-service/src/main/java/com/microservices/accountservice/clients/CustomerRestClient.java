package com.microservices.accountservice.clients;

import com.microservices.accountservice.model.Customer;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "CUSTOMER-SERVICE")
public interface CustomerRestClient {
    @GetMapping("/customers/{id}")
    @CircuitBreaker(name = "customer-down", fallbackMethod = "defaultCustomer")
    public Customer findById(@PathVariable Long id);

    @GetMapping("/customers")
    public List<Customer> findAll();



    default Customer defaultCustomer(Long id , Exception e){
        return Customer.builder()
                .id(id)
                .firstName("Customer not found")
                .email("Customer not found")
                .lastName("Customer not found")
                .build();

    }

}
