package net.tayebi.orderservice.commande.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.tayebi.orderservice.query.enums.OrderStatus;
//import net.tayebi.orderservice.enums.OrderStatus;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Setter
public class OrderStatusChangedEvent {
    private String id;
    private OrderStatus newStatus;
}