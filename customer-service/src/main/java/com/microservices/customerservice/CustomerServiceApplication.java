package com.microservices.customerservice;

import com.microservices.customerservice.config.GlobalConfig;
import com.microservices.customerservice.entities.Customer;
import com.microservices.customerservice.repos.CustomerRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
@EnableConfigurationProperties(GlobalConfig.class)
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }


















    @Bean
    CommandLineRunner cm(CustomerRepo cr)
    {
        return new CommandLineRunner(){
            @Override
            public void run(String...args){
                List<Customer> customers =List.of(Customer.builder()
                        .firstName("Viet").email("e@gmail.com")
                        .build(),Customer.builder()
                        .firstName("ali").email("ali@gmail.com")
                        .build());
                cr.saveAll( customers
                );
            }
        };
    }
}
