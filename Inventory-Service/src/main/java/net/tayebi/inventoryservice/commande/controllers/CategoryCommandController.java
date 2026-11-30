package net.tayebi.inventoryservice.commande.controllers;
import net.tayebi.inventoryservice.commande.commandes.CreateCategoryCommand;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/commands/categories")
public class CategoryCommandController {

    private final CommandGateway commandGateway;

    public CategoryCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping
//    @PreAuthorize("hasAuthority('ADMIN')")
    public CompletableFuture<String> create(@RequestBody CreateCategoryRequest request) {
        return commandGateway.send(new CreateCategoryCommand(
                UUID.randomUUID().toString(),
                request.name(),
                request.description()));
    }

    public record CreateCategoryRequest(String name, String description) {}
}