package net.tayebi.orderservice.query.controllers;

import net.tayebi.orderservice.query.entities.Order;
import net.tayebi.orderservice.query.queries.GetAllOrdersQuery;
import net.tayebi.orderservice.query.queries.GetOrderByIdQuery;
import net.tayebi.orderservice.query.queries.GetOrdersByCustomerQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/orders")
public class OrderQueryController {

    private final QueryGateway queryGateway;

    public OrderQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping
//    @PreAuthorize("hasAnyAuthority('USER','ADMIN')")
    public CompletableFuture<List<Order>> all() {
        return queryGateway.query(new GetAllOrdersQuery(),
                ResponseTypes.multipleInstancesOf(Order.class));
    }

    @GetMapping("/{id}")
//    @PreAuthorize("hasAnyAuthority('USER','ADMIN')")
    public CompletableFuture<Order> byId(@PathVariable String id) {
        return queryGateway.query(new GetOrderByIdQuery(id),
                ResponseTypes.instanceOf(Order.class));
    }

    @GetMapping("/customer/{customerId}")
//    @PreAuthorize("hasAnyAuthority('USER','ADMIN')")
    public CompletableFuture<List<Order>> byCustomer(@PathVariable String customerId) {
        return queryGateway.query(new GetOrdersByCustomerQuery(customerId),
                ResponseTypes.multipleInstancesOf(Order.class));
    }
}