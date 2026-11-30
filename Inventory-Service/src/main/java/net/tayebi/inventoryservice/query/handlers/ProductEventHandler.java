package net.tayebi.inventoryservice.query.handlers;

import lombok.extern.slf4j.Slf4j;
import net.tayebi.inventoryservice.commande.events.ProductCreatedEvent;
import net.tayebi.inventoryservice.commande.events.StockUpdatedEvent;
import net.tayebi.inventoryservice.query.entities.Product;
import net.tayebi.inventoryservice.query.repository.ProductRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ProductEventHandler {

    private final ProductRepository repository;

    public ProductEventHandler(ProductRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(ProductCreatedEvent event) {
        log.info("Query side : ProductCreatedEvent received");
        repository.save(Product.builder()
                .id(event.getId())
                .name(event.getName())
                .price(event.getPrice())
                .quantity(event.getQuantity())
                .status(event.getStatus())
                .categoryId(event.getCategoryId())
                .build());
    }

    @EventHandler
    public void on(StockUpdatedEvent event) {
        log.info("Query side : StockUpdatedEvent received");
        Product product = repository.findById(event.getId())
                .orElseThrow(() -> new IllegalStateException("Produit introuvable : " + event.getId()));
        product.setQuantity(event.getNewQuantity());
        product.setStatus(event.getNewStatus());
        repository.save(product);
    }
}