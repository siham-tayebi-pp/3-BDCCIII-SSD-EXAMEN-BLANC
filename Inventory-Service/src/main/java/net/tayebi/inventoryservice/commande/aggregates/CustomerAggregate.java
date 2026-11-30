package net.tayebi.inventoryservice.commande.aggregates;

import lombok.extern.slf4j.Slf4j;
import net.tayebi.customerservice.commande.commandes.CreateCustomerCommand;
import net.tayebi.customerservice.commande.events.CustomerCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
public class CustomerAggregate {

    @AggregateIdentifier
    private String id;
    private String email;

    public CustomerAggregate() {}

    @CommandHandler
    public CustomerAggregate(CreateCustomerCommand cmd) {
        if (cmd.getEmail() == null || !cmd.getEmail().contains("@"))
            throw new IllegalArgumentException("Email invalide");
        AggregateLifecycle.apply(new CustomerCreatedEvent(
                cmd.getId(), cmd.getName(), cmd.getAddress(), cmd.getEmail(), cmd.getPhone()));
    }

    @EventSourcingHandler
    public void on(CustomerCreatedEvent event) {
        this.id = event.getId();
        this.email = event.getEmail();
    }
}