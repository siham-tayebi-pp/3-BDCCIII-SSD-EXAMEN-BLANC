package net.tayebi.inventoryservice.query.handlers;

import net.tayebi.inventoryservice.commande.events.CategoryCreatedEvent;
import net.tayebi.inventoryservice.query.entities.Category;
import net.tayebi.inventoryservice.query.repository.CategoryRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class CategoryEventHandler {

    private final CategoryRepository repository;

    public CategoryEventHandler(CategoryRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(CategoryCreatedEvent event) {
        log.info("Query side : CategoryCreatedEvent received");
        repository.save(Category.builder()
                .id(event.getId())
                .name(event.getName())
                .description(event.getDescription())
                .build());
    }
}