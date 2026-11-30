package net.tayebi.customerservice.commande.controllers;


import net.tayebi.customerservice.commande.commandes.CreateCustomerCommand;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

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