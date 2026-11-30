package net.tayebi.inventoryservice.commande.aggregates;

import net.tayebi.inventoryservice.commande.commandes.CreateProductCommand;
import net.tayebi.inventoryservice.commande.commandes.UpdateStockCommand;
import net.tayebi.inventoryservice.commande.events.ProductCreatedEvent;
import net.tayebi.inventoryservice.commande.events.StockUpdatedEvent;
import net.tayebi.inventoryservice.enums.ProductStatus;
import org.axonframework.commandhandling.CommandExecutionException;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Map;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;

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

        int newQuantity = quantity + cmd.getDelta();
        if (newQuantity < 0)
            throw new IllegalStateException("Stock insuffisant");

        // Règle de statut calculée dans la fonction de décision
        ProductStatus newStatus = status;
        if (newQuantity == 0)
            newStatus = ProductStatus.RUPTURE;
        else if (status == ProductStatus.RUPTURE)
            newStatus = ProductStatus.DISPONIBLE;

        // 3 arguments, conforme au constructeur de StockUpdatedEvent
        AggregateLifecycle.apply(new StockUpdatedEvent(cmd.getId(), newQuantity, newStatus));
    }

    @EventSourcingHandler
    public void on(ProductCreatedEvent e) {
        this.id = e.getId();
        this.quantity = e.getQuantity();
        this.status = e.getStatus();
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handle(Exception ex) {
        // Remonte jusqu'à l'exception d'origine (celle levée par l'agrégat ou le handler)
        Throwable root = ex;
        while (root.getCause() != null && (root instanceof CompletionException
                || root instanceof ExecutionException
                || root instanceof CommandExecutionException)) {
            root = root.getCause();
        }

        HttpStatus status;
        if (root instanceof IllegalArgumentException || root instanceof IllegalStateException) {
            status = HttpStatus.BAD_REQUEST;          // 400 : erreur métier
        } else if (root.getMessage() != null && root.getMessage().contains("introuvable")) {
            status = HttpStatus.NOT_FOUND;            // 404 : ressource absente
        } else {
            status = HttpStatus.INTERNAL_SERVER_ERROR;
        }

        return ResponseEntity.status(status).body(Map.of(
                "status", status.value(),
                "error", status.getReasonPhrase(),
                "message", root.getMessage() != null ? root.getMessage() : "Erreur inattendue",
                "path", ""
        ));
    }

    @EventSourcingHandler
    public void on(StockUpdatedEvent e) {
        // Recopie simplement l'état déjà calculé
        this.quantity = e.getNewQuantity();
        this.status = e.getNewStatus();
    }
}