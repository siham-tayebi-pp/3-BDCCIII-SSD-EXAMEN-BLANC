package net.tayebi.orderservice.query.handlers;

import net.tayebi.orderservice.query.entities.Order;
import net.tayebi.orderservice.query.queries.GetAllOrdersQuery;
import net.tayebi.orderservice.query.queries.GetOrderByIdQuery;
import net.tayebi.orderservice.query.queries.GetOrdersByCustomerQuery;
//import net.tayebi.orderservice.query.repositories.OrderRepository;
import net.tayebi.orderservice.query.repository.OrderRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderQueryHandler {

    private final OrderRepository repository;

    public OrderQueryHandler(OrderRepository repository) {
        this.repository = repository;
    }

    @QueryHandler
    public List<Order> handle(GetAllOrdersQuery query) {
        return repository.findAll();
    }

    @QueryHandler
    public Order handle(GetOrderByIdQuery query) {
        return repository.findById(query.getId())
                .orElseThrow(() -> new RuntimeException("Commande introuvable : " + query.getId()));
    }

    @QueryHandler
    public List<Order> handle(GetOrdersByCustomerQuery query) {
        return repository.findByCustomerId(query.getCustomerId());
    }
}