package net.tayebi.inventoryservice.commande.commandes;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@AllArgsConstructor
public class UpdateStockCommand {
    @TargetAggregateIdentifier
    private String id;
    private int delta;   // positif pour un réapprovisionnement, négatif pour une sortie
}
