package net.tayebi.inventoryservice.commande.commandes;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.tayebi.inventoryservice.enums.ProductStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;



@Getter @AllArgsConstructor
public class CreateProductCommand {
    @TargetAggregateIdentifier
    private String id;
    private String name;
    private double price;
    private int quantity;
    private ProductStatus status;
    private String categoryId;
}









