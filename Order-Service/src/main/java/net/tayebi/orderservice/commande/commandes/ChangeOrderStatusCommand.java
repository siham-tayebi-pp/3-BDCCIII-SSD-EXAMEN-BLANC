package net.tayebi.orderservice.commande.commandes;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.tayebi.orderservice.query.enums.OrderStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

// Commande : identifiant de l'agrégat annoté @TargetAggregateIdentifier
@Getter @AllArgsConstructor
public class ChangeOrderStatusCommand {
    @TargetAggregateIdentifier
    private String id;
    private OrderStatus newStatus;
}

