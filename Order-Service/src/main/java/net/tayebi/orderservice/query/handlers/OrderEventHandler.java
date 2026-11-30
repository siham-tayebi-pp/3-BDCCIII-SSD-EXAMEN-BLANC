package net.tayebi.orderservice.query.handlers;

import net.tayebi.orderservice.commande.events.OrderCreatedEvent;
import net.tayebi.orderservice.commande.events.OrderStatusChangedEvent;
import net.tayebi.orderservice.query.entities.Order;
import net.tayebi.orderservice.query.entities.OrderLine;
import net.tayebi.orderservice.query.enums.OrderStatus;
import net.tayebi.orderservice.query.repository.OrderRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderEventHandler {

    private final OrderRepository repository;

    public OrderEventHandler(OrderRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(OrderCreatedEvent event) {
        // Les lignes de l'événement sont converties en lignes de la base de lecture
        List<OrderLine> lines = event.getLines().stream()
                .map(l -> new OrderLine(
                        l.getProductId(),
                        l.getQuantity(),
                        l.getUnitPrice(),
                        l.getDiscount()))
                .toList();

        Order order = Order.builder()
                .id(event.getId())
                .customerId(event.getCustomerId())
                .orderDate(event.getOrderDate())
                .deliveryDate(event.getDeliveryDate())
                .deliveryAddress(event.getDeliveryAddress())
                .status(OrderStatus.CREATED)
                .lines(lines)
                .build();

        repository.save(order);
    }

    @EventHandler
    public void on(OrderStatusChangedEvent event) {
        repository.findById(event.getId()).ifPresent(order -> {
            order.setStatus(event.getNewStatus());
            repository.save(order);
        });
    }
}