package net.tayebi.inventoryservice.commande.commandes;

import lombok.AllArgsConstructor;
import lombok.Getter;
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

public record ProductCreatedEvent(String id, String name, double price,
                                  int quantity, ProductStatus status, String categoryId) {}

@Getter @AllArgsConstructor
public class UpdateStockCommand {
    @TargetAggregateIdentifier
    private String id;
    private int delta;   // positif pour un réapprovisionnement, négatif pour une sortie
}

public record StockUpdatedEvent(String id, int newQuantity) {}

