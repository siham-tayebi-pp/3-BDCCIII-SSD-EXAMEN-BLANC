package net.tayebi.inventoryservice.commande.controllers;

import net.tayebi.inventoryservice.commande.commandes.CreateCategoryCommand;
import net.tayebi.inventoryservice.commande.commandes.CreateProductCommand;
import net.tayebi.inventoryservice.commande.commandes.UpdateStockCommand;
import net.tayebi.inventoryservice.enums.ProductStatus;
import net.tayebi.inventoryservice.query.entities.Category;
import net.tayebi.inventoryservice.query.queries.GetCategoryByIdQuery;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/products")
public class ProductCommandController {

    private final CommandGateway commandGateway;
    private final QueryGateway queryGateway;

    public ProductCommandController(CommandGateway commandGateway, QueryGateway queryGateway) {
        this.commandGateway = commandGateway;
        this.queryGateway = queryGateway;
    }

    // Création : vérifie d'abord que la catégorie existe côté Query
    @PostMapping
//    @PreAuthorize("hasAuthority('ADMIN')")
    public CompletableFuture<String> create(@RequestBody CreateProductRequest request) {
        return queryGateway.query(
                        new GetCategoryByIdQuery(request.categoryId()),
                        ResponseTypes.instanceOf(Category.class))
                .thenCompose(category -> commandGateway.send(new CreateProductCommand(
                        UUID.randomUUID().toString(),
                        request.name(),
                        request.price(),
                        request.quantity(),
                        ProductStatus.DISPONIBLE,
                        category.getId())));
    }

    // Mise à jour du stock : delta positif (entrée) ou négatif (sortie)
    @PutMapping("/{id}/stock")
//    @PreAuthorize("hasAuthority('ADMIN')")
    public CompletableFuture<String> updateStock(@PathVariable String id,
                                                 @RequestBody UpdateStockRequest request) {
        return commandGateway.send(new UpdateStockCommand(id, request.delta()));
    }

    public record CreateProductRequest(String name, double price, int quantity, String categoryId) {}

    public record UpdateStockRequest(int delta) {}
}
