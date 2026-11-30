package net.tayebi.inventoryservice.commande.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor

public class StockUpdatedEvent{
   private String id;
   private int newQuantity;

}
