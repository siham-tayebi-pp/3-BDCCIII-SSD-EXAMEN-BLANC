package net.tayebi.customerservice.commande.commandes;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

// Commande : identifiant de l'agrégat annoté @TargetAggregateIdentifier
@Getter @AllArgsConstructor
public class CreateCustomerCommand {
    @TargetAggregateIdentifier
    private String id;
    private String name;
    private String address;
    private String email;
    private String phone;
}

