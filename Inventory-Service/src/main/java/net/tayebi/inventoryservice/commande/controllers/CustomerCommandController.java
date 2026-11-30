package net.tayebi.inventoryservice.commande.controllers;


import net.tayebi.customerservice.commande.commandes.CreateCustomerCommand;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/customers")
public class CustomerCommandController {

    private final CommandGateway commandGateway;

    public CustomerCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping
    public CompletableFuture<String> create(@RequestBody CreateCustomerRequest req) {
        return commandGateway.send(new CreateCustomerCommand(
                UUID.randomUUID().toString(), req.name(), req.address(), req.email(), req.phone()));
    }

    public record CreateCustomerRequest(String name, String address, String email, String phone) {}
}