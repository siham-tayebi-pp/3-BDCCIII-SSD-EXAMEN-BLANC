package net.tayebi.orderservice.model;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Customer {
    private String id;
    private String name;
    private String address;
    private String email;
    private String phone;
}