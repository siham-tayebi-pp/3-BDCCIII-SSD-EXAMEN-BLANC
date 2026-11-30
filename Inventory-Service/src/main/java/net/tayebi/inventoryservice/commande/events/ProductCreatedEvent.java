package net.tayebi.inventoryservice.commande.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.tayebi.inventoryservice.enums.ProductStatus;

@Getter
@NoArgsConstructor
@AllArgsConstructor

// Événement immuable
public class ProductCreatedEvent{
    private  String id;
    private  String name ;
    private  double price;
    private  int quantity ;
    private  ProductStatus status;
    private  String categoryId;

}