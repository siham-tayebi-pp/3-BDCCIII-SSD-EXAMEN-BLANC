package net.tayebi.inventoryservice.commande.aggregates;

import lombok.extern.slf4j.Slf4j;
import net.tayebi.inventoryservice.commande.commandes.CreateCategoryCommand;
import net.tayebi.inventoryservice.commande.events.CategoryCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
public class CategoryAggregate {

    @AggregateIdentifier
    private String id;
    private String name;

    public CategoryAggregate() {}

    // Fonction de décision : règles métier avant l'émission de l'événement
    @CommandHandler
    public CategoryAggregate(CreateCategoryCommand cmd) {
        log.info("CreateCategoryCommand received");
        if (cmd.getName() == null || cmd.getName().isBlank())
            throw new IllegalArgumentException("Le nom de la catégorie est obligatoire");
        AggregateLifecycle.apply(new CategoryCreatedEvent(
                cmd.getId(), cmd.getName(), cmd.getDescription()));
    }


    // Fonction d'évolution : mise à jour de l'état
    @EventSourcingHandler
    public void on(CategoryCreatedEvent event) {
        log.info("CategoryCreatedEvent occurred");
        this.id = event.getId();
        this.name = event.getName();
    }
}