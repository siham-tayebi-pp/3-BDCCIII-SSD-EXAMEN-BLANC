package net.tayebi.inventoryservice.commande.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.tayebi.inventoryservice.enums.ProductStatus;

@Getter
@NoArgsConstructor
@AllArgsConstructor

public class StockUpdatedEvent{
   private String id;
   private int newQuantity;
   private ProductStatus newStatus;

}
