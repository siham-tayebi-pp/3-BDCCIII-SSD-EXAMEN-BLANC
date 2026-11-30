package net.tayebi.inventoryservice.commande.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor

// Événement immuable
public class CustomerCreatedEvent{
   private String id;
    private   String name;
    private String address;
    private  String email;
    private String phone;
}