package net.tayebi.orderservice.commande.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class OrderCreatedEvent {

    private String id;
    private String customerId;
    private Instant orderDate;
    private Instant deliveryDate;
    private String deliveryAddress;
    private List<OrderLine> lines;
}