package com.microservices.accountservice.model;

import com.netflix.discovery.provider.Serializer;
import lombok.*;


@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor @Builder
public class Customer {
    private long id ;
    private String firstName ;
    private String lastName ;
    private String email ;
}
