package net.tayebi.inventoryservice.commande.commandes;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@AllArgsConstructor
public class CreateCategoryCommand {
    @TargetAggregateIdentifier
    private String id;
    private String name;
    private String description;
}