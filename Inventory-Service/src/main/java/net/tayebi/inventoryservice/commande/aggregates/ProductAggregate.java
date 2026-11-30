package net.tayebi.inventoryservice.commande.aggregates;

import net.tayebi.inventoryservice.commande.commandes.CreateProductCommand;
import net.tayebi.inventoryservice.commande.commandes.UpdateStockCommand;
import net.tayebi.inventoryservice.commande.events.ProductCreatedEvent;
import net.tayebi.inventoryservice.commande.events.StockUpdatedEvent;
import net.tayebi.inventoryservice.enums.ProductStatus;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class ProductAggregate {

    @AggregateIdentifier
    private String id;
    private int quantity;
    private ProductStatus status;

    public ProductAggregate() {}

    @CommandHandler
    public ProductAggregate(CreateProductCommand cmd) {
        if (cmd.getPrice() <= 0)
            throw new IllegalArgumentException("Le prix doit être positif");
        if (cmd.getQuantity() < 0)
            throw new IllegalArgumentException("La quantité ne peut pas être négative");
        AggregateLifecycle.apply(new ProductCreatedEvent(cmd.getId(), cmd.getName(),
                cmd.getPrice(), cmd.getQuantity(), cmd.getStatus(), cmd.getCategoryId()));
    }

    @CommandHandler
    public void handle(UpdateStockCommand cmd) {
        if (status == ProductStatus.ABANDON)
            throw new IllegalStateException("Produit abandonné : stock non modifiable");
        if (quantity + cmd.getDelta() < 0)
            throw new IllegalStateException("Stock insuffisant");
        AggregateLifecycle.apply(new StockUpdatedEvent(cmd.getId(), quantity + cmd.getDelta()));
    }

    @EventSourcingHandler
    public void on(ProductCreatedEvent e) {
        this.id = e.getId();
        this.quantity = e.getQuantity();
        this.status = e.getStatus();
    }

    @EventSourcingHandler
    public void on(StockUpdatedEvent e) {
        this.quantity = e.getNewQuantity();
        if (this.quantity == 0) this.status = ProductStatus.RUPTURE;
    }
}