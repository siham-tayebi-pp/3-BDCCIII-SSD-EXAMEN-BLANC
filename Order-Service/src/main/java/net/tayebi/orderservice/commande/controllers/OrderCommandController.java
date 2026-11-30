package net.tayebi.orderservice.commande.controllers;

import net.tayebi.orderservice.commande.commandes.ChangeOrderStatusCommand;
import net.tayebi.orderservice.commande.commandes.CreateOrderCommand;
import net.tayebi.orderservice.commande.events.OrderLine;
import net.tayebi.orderservice.commande.services.OrderValidationService;
//import net.tayebi.orderservice.enums.OrderStatus;
import net.tayebi.orderservice.query.enums.OrderStatus;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/orders")
public class OrderCommandController {

    private final CommandGateway commandGateway;
    private final OrderValidationService validationService;

    public OrderCommandController(CommandGateway commandGateway,
                                  OrderValidationService validationService) {
        this.commandGateway = commandGateway;
        this.validationService = validationService;
    }

    @PostMapping
//    @PreAuthorize("hasAnyAuthority('USER','ADMIN')")
    public CompletableFuture<String> create(@RequestBody CreateOrderRequest request) {
        List<OrderLine> lines = validationService.validateAndBuildLines(
                request.customerId(), request.lines());

        return commandGateway.send(new CreateOrderCommand(
                UUID.randomUUID().toString(),
                request.customerId(),
                request.deliveryDate(),
                request.deliveryAddress(),
                lines));
    }

    @PutMapping("/{id}/status")
//    @PreAuthorize("hasAuthority('ADMIN')")
    public CompletableFuture<String> changeStatus(@PathVariable String id,
                                                  @RequestBody ChangeStatusRequest request) {
        return commandGateway.send(new ChangeOrderStatusCommand(id, request.status()));
    }

    public record CreateOrderRequest(String customerId, Instant deliveryDate,
                                     String deliveryAddress, List<OrderLineRequest> lines) {}

    public record OrderLineRequest(String productId, int quantity, double discount) {}

    public record ChangeStatusRequest(OrderStatus status) {}
}