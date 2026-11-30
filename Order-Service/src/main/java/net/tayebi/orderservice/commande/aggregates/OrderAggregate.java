package net.tayebi.orderservice.commande.aggregates;

import net.tayebi.orderservice.commande.commandes.ChangeOrderStatusCommand;
import net.tayebi.orderservice.commande.commandes.CreateOrderCommand;
import net.tayebi.orderservice.commande.events.OrderCreatedEvent;
import net.tayebi.orderservice.commande.events.OrderStatusChangedEvent;
import net.tayebi.orderservice.query.enums.OrderStatus;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.Instant;

@Aggregate
public class OrderAggregate {

    @AggregateIdentifier
    private String id;

    private OrderStatus status;

    public OrderAggregate() {}

    // Création d'une commande
    @CommandHandler
    public OrderAggregate(CreateOrderCommand cmd) {

        if (cmd.getLines() == null || cmd.getLines().isEmpty()) {
            throw new IllegalArgumentException(
                    "Une commande doit contenir au moins une ligne"
            );
        }

        AggregateLifecycle.apply(
                new OrderCreatedEvent(
                        cmd.getId(),
                        cmd.getCustomerId(),
                        Instant.now(),
                        cmd.getDeliveryDate(),
                        cmd.getDeliveryAddress(),
                        cmd.getLines()
                )
        );
    }

    // Changement de statut
    @CommandHandler
    public void handle(ChangeOrderStatusCommand cmd) {

        if (status == OrderStatus.ABANDONED ||
                status == OrderStatus.DELIVERED) {

            throw new IllegalStateException("Statut figé : " + status);
        }

        if (status == cmd.getNewStatus()) {
            throw new IllegalStateException(
                    "Le statut est déjà " + status
            );
        }

        AggregateLifecycle.apply(
                new OrderStatusChangedEvent(
                        cmd.getId(),
                        cmd.getNewStatus()
                )
        );
    }

    // Événement de création
    @EventSourcingHandler
    public void on(OrderCreatedEvent e) {

        this.id = e.getId();
        this.status = OrderStatus.CREATED;
    }

    // Événement de changement de statut
    @EventSourcingHandler
    public void on(OrderStatusChangedEvent e) {

        this.status = e.getNewStatus();
    }
}